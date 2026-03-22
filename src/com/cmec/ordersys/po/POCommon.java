package com.cmec.ordersys.po;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.cmec.ordersys.beans.DateQuantityVal;
import com.cmec.ordersys.beans.OrderProductKey;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.common.template.QueryCallback;

public class POCommon {
	static Log logger = LogFactory.getLog(POCommon.class);
	
	static Map<OrderProductKey, Float> getSumStorehouseEntryMap(String supplierNo) {
		
		String strQuery
			= "SELECT a.purchase_order_no, a.product_id, ISNULL(SUM(ISNULL(a.quantity,0)),0) AS sum_entry_quantity "
			+ "FROM storehouse_entry AS a "
			+ "JOIN purchase_orders AS b ON b.order_no=a.purchase_order_no "
			+ "WHERE b.supplier_no='" + supplierNo + "' "
			+ "GROUP BY a.purchase_order_no, a.product_id "
			+ "ORDER BY a.purchase_order_no, a.product_id ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				Map<OrderProductKey, Float> map	= new HashMap<OrderProductKey, Float>();
				while (rs.next()) {
					OrderProductKey k = new OrderProductKey(rs.getString("purchase_order_no"), rs.getInt("product_id"));
					map.put(k, Float.valueOf(rs.getFloat("sum_entry_quantity")));
				}
				return map;
			}
		};
		
		return (Map<OrderProductKey, Float>) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
	
	public static Map<OrderProductKey, List<PurchaseOrderDetail> > getPurchaseOrderDetailMap(String supplierNo) {
			
		String strQuery
			= "SELECT a.*, b.order_date, c.product_no, c.version_no, c.product_name "
			+ "FROM purchase_order_detail AS a "
			+ "JOIN purchase_orders AS b ON b.order_no=a.order_no "
			+ "JOIN products AS c ON c.product_id=a.product_id "
			+ "WHERE (b.disused IS NULL OR b.disused<>1) "
			+ "AND supplier_no='" + supplierNo + "' "
//			+ "AND (a.status IS NULL OR a.status<>" + PurchaseOrderDetail.STATUS_CMEC_CONFIRMED + ") "
			+ "ORDER BY a.order_no, a.product_id, a.delivery_date ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				Map<OrderProductKey, List<PurchaseOrderDetail> > map
					= new HashMap<OrderProductKey, List<PurchaseOrderDetail> >();
				
				while (rs.next()) {
					String purchaseOrderNo = rs.getString("order_no");
					int productId = rs.getInt("product_id");
					OrderProductKey k = new OrderProductKey(purchaseOrderNo, productId);
					List<PurchaseOrderDetail> list = map.get(k);
					if (list == null) {
						list = new ArrayList<PurchaseOrderDetail>();
						map.put(k, list);
					}
					PurchaseOrderDetail pod = new PurchaseOrderDetail();
					pod.setPurchaseOrderNo(purchaseOrderNo);
					pod.setProductId(productId);
					pod.setProductNo(rs.getString("product_no"));
					pod.setVersionNo(rs.getString("version_no"));
					pod.setProductName(rs.getString("product_name"));
					pod.setPrice(rs.getDouble("price"));
					pod.setReqQuantity(rs.getFloat("quantity"));
					pod.setResidualQuantity(rs.getFloat("quantity"));
					pod.setDeliveryDate(rs.getDate("delivery_date"));
					pod.setDetailId(rs.getInt("detail_id"));
					pod.setSuppForecastDate(rs.getDate("supp_forecast_date"));
					pod.setSuppConfirmDate(rs.getDate("supp_confirm_date"));
					pod.setStatus(rs.getInt("status"));
					pod.setOrderDate(rs.getDate("order_date"));
					pod.setSuppForecastRemark(rs.getString("supp_forecast_remark"));
					pod.setForecastFeedbackRemark(rs.getString("forecast_feedback_remark"));
					list.add(pod);
				}
				return map;
			}
		};
		
		return (Map<OrderProductKey, List<PurchaseOrderDetail>>) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
	
	public static List<PurchaseOrderDetail> getUnfinishedPurchaseOrderDetailList(String supplierNo) {
		Map<OrderProductKey, Float> sseMap = getSumStorehouseEntryMap(supplierNo);
		Map<OrderProductKey, List<PurchaseOrderDetail> > detailMap
			= getPurchaseOrderDetailMap(supplierNo);
		
		List<PurchaseOrderDetail> retList = new ArrayList<PurchaseOrderDetail>();
		PurchaseOrderDetail pod;
		for (OrderProductKey k : sseMap.keySet()) {
			float sseQty = sseMap.get(k).floatValue();
			List<PurchaseOrderDetail> podList = detailMap.get(k);
			if (podList == null) continue;
			for (int i=0; i<podList.size() && sseQty > 0; i++) {
				pod = podList.get(i);
				float qty = Math.min(pod.getResidualQuantity(), sseQty);
				pod.setResidualQuantity(pod.getResidualQuantity() - qty);
				sseQty -= qty;
			}
		}
		for (OrderProductKey k : detailMap.keySet()) {
			List<PurchaseOrderDetail> podList = detailMap.get(k);
			for (int i=0; i<podList.size(); i++) {
				pod = podList.get(i);
				if (pod.getResidualQuantity() > 0) {
					retList.add(pod);
				}
			}
		}
		Collections.sort(retList, new PODDeliDatePreComparator());
		return retList;
	}
	
	public static boolean hasSupplierUnforecasted(String supplierNo) {
		
		String strQuery
			= "SELECT 'true' AS result "
			+ "WHERE EXISTS ("
			+ "	SELECT a.order_no, a.product_id, a.delivery_date "
			+ "	FROM purchase_order_detail AS a "
			+ "	JOIN purchase_orders AS b ON b.order_no=a.order_no "
			+ "	WHERE (b.disused IS NULL OR b.disused<>1) "
			+ "	AND b.supplier_no='" + supplierNo + "' "
			+ "	AND (a.status IS NULL OR a.status<>" + PurchaseOrderDetail.STATUS_CMEC_ACKED + ") "
			+ "	AND (a.supp_forecast_date IS NULL OR a.status=" + PurchaseOrderDetail.STATUS_CMEC_REJECTED + ") "
			+ ") ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					String result = rs.getString("result");
					if ("true".equals(result)) {
						return Boolean.TRUE;
					} else {
						return Boolean.FALSE;
					}
				} else {
					return Boolean.FALSE;
				}
			}
		};
		
		return (Boolean) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
	
	static Map<OrderProductKey, List<DateQuantityVal> > getStorehouseEntryMap(String supplierNo) {
		
		String strQuery
			= "SELECT a.purchase_order_no, a.product_id, a.entry_date, ISNULL(a.quantity,0) AS quantity "
			+ "FROM storehouse_entry AS a "
			+ "JOIN purchase_orders AS b ON b.order_no=a.purchase_order_no "
			+ "WHERE b.supplier_no='" + supplierNo + "' "
			+ "ORDER BY a.purchase_order_no, a.product_id ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				Map<OrderProductKey, List<DateQuantityVal> > map 
					= new HashMap<OrderProductKey, List<DateQuantityVal> >();
				while (rs.next()) {
					OrderProductKey k = new OrderProductKey(rs.getString("purchase_order_no"), rs.getInt("product_id"));
					List<DateQuantityVal> list = map.get(k);
					if (list == null) {
						list = new ArrayList<DateQuantityVal>();
						map.put(k, list);
					}
					DateQuantityVal dqVal = new DateQuantityVal(rs.getDate("entry_date"), rs.getFloat("quantity"));
					list.add(dqVal);
				}
				return map;
			}
		};
		
		return (Map<OrderProductKey, List<DateQuantityVal>>) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
	
	public static List<SuppFulfillment> getSuppFulfillmentList(String supplierNo) {
		Map<OrderProductKey, List<PurchaseOrderDetail> > podMap = getPurchaseOrderDetailMap(supplierNo);
		Map<OrderProductKey, List<DateQuantityVal> > seMap = getStorehouseEntryMap(supplierNo);
		List<SuppFulfillment> suppFulfillmentList = new ArrayList<SuppFulfillment>();
		for (OrderProductKey k : podMap.keySet()) {
			SuppFulfillment suppFulfillment = new SuppFulfillment();
			suppFulfillment.setPurchaseOrderDetailList(podMap.get(k));
			suppFulfillment.setStorehouseEntryDateQuantityList(seMap.get(k));
			suppFulfillmentList.add(suppFulfillment);
		}
		Collections.sort(suppFulfillmentList);
		return suppFulfillmentList;
	}
}
