/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-20
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.po;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.commons.lang.StringUtils;

import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;

public class POShareQry {
	public static SuppApplyChangeInfo getSuppApplyChangeInfo(final Long uid) {
		String sql = "SELECT a.*, b.order_sender AS user_name, s.supplier_no, s.supplier_name " +
				"FROM po_supp_apply_change AS a " +
				"LEFT JOIN purchase_orders AS b ON b.order_no=a.purchase_order_no " +
				"LEFT JOIN suppliers AS s ON s.supplier_no=b.supplier_no " +
				"WHERE a.uid=? ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				SuppApplyChangeInfo result = null;
				if (rs.next()) {
					result = new SuppApplyChangeInfo();
					result.setUid(uid);
					result.setPurchaseOrderNo(rs.getString("purchase_order_no"));
					result.setOrderDate(rs.getDate("order_date"));
					result.setDetailId(rs.getLong("detail_id"));
					result.setProductNo(rs.getString("product_no"));
					result.setVersionNo(rs.getString("version_no"));
					result.setResidualQuantity(rs.getDouble("residual_quantity"));
					result.setDeliveryDate(rs.getDate("delivery_date"));
					result.setSuppForecastDate(rs.getDate("supp_forecast_date"));
					result.setSuppForecastRemark(rs.getString("supp_forecast_remark"));
					result.setSuppApplyDate(rs.getDate("supp_apply_date"));
					
					result.setUserName(StringUtils.trim(rs.getString("user_name")));
					result.setSupplierNo(StringUtils.trim(rs.getString("supplier_no")));
					result.setSupplierName(rs.getString("supplier_name"));
				}
				return result;
			}
		};
		
		return (SuppApplyChangeInfo) JdbcTemplate.doQueryCallback(callback, sql, new Long[] {uid});
	}
}
