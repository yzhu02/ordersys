package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cmec.ordersys.OrderSysConstants;
import com.cmec.ordersys.beans.CustomerInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.so.DeliveryRecordItem;

public class DeliveryRecordsServlet extends AbstractConnHttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		CustomerInfo custInfo = (CustomerInfo) session.getAttribute("customerInfo");
		if (custInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		String outDateFrom = request.getParameter("fromDate");
		String outDateEnd = request.getParameter("endDate");
		String orderNo = request.getParameter("orderNo");
		String partNo = request.getParameter("partNo");
		List<DeliveryRecordItem> deliveryRecordList = getDeliveryRecordList(custInfo.getCustomerNo(), outDateFrom, outDateEnd, orderNo, partNo);
		session.setAttribute("deliveryRecordList", deliveryRecordList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/delivery_records_result.jsp");
		dispatcher.forward(request, response);
	}
	
	List<DeliveryRecordItem> getDeliveryRecordList(String customerNo, String outDateFrom, String outDateEnd, String orderNo, String partNo) {
		final List<DeliveryRecordItem> list = new ArrayList<DeliveryRecordItem>();
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT a.*, b.*, ")
		.append("  c.product_no, c.version_no, c.product_name, ")
		.append("  d.price, d.price * b.quantity AS amount, ")
		.append("  e.order_date, ")
		.append("  f.customer_name, ")
		.append("  e.customer_order_no ")
		.append("FROM out_transport AS a ")
		.append("JOIN out_transport_detail AS b ON b.out_transport_no=a.out_transport_no ")
		.append("JOIN products AS c ON c.product_id=b.product_id ")
		.append("JOIN ( ")
		.append("	SELECT order_no, product_id, AVG(price) AS price ")
		.append("  FROM export_order_detail GROUP BY order_no,product_id ")
		.append(") AS d ON d.order_no=b.order_no AND d.product_id=b.product_id ")
		.append("JOIN export_orders AS e ON e.order_no=b.order_no ")
		.append("LEFT JOIN customers AS f ON f.customer_no=a.customer_no ")
		.append("WHERE (a.disused IS NULL OR a.disused<>1) ")
//		.append("AND a.status<>").append(OrderSysConstants.OUT_TRANSPORT_STATUS_PREOUT).append(" ")
		.append("AND a.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ")
		.append("AND a.customer_no='").append(customerNo).append("' ");
		if (outDateFrom != null && !"".equals(outDateFrom.trim())) {
			strBuf.append("AND (a.out_date>='").append(outDateFrom).append("' ");
		}
		if (outDateEnd != null && !"".equals(outDateEnd.trim())) {
			strBuf.append("AND a.out_date<='").append(outDateEnd).append("') ");
		}
		if (orderNo != null && !"".equals(orderNo.trim())) {
			String tmpOrderNo = orderNo;
			tmpOrderNo = tmpOrderNo.replace('*', '%');
			tmpOrderNo = tmpOrderNo.replace('?', '_');
			if (tmpOrderNo.indexOf('%') != -1 || tmpOrderNo.indexOf('_') != -1) {
				strBuf.append("AND b.order_no LIKE '").append(tmpOrderNo).append("' ");
			} else {
				strBuf.append("AND b.order_no='").append(orderNo).append("' ");
			}
		}
		if (partNo != null && !"".equals(partNo.trim())) {
			String tmpPartNo = partNo;
			tmpPartNo = tmpPartNo.replace('*', '%');
			tmpPartNo = tmpPartNo.replace('?', '_');
			if (tmpPartNo.indexOf('%') != -1 || tmpPartNo.indexOf('_') != -1) {
				strBuf.append("AND c.product_no LIKE '").append(tmpPartNo).append("' ");
			} else {
				strBuf.append("AND c.product_no='").append(partNo).append("' ");
			}
		}
		strBuf.append("ORDER BY a.out_transport_no, b.order_no, c.product_no, c.version_no ");

		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					DeliveryRecordItem item = new DeliveryRecordItem();
					item.setOrderDate(rs.getDate("order_date"));
					item.setCustomerName(rs.getString("customer_name"));
					item.setCustomerOrderNo(rs.getString("customer_order_no"));
					item.setExportOrderNo(rs.getString("order_no"));
					item.setProductNo(rs.getString("product_no"));
					item.setVersionNo(rs.getString("version_no"));
					item.setPrice(rs.getFloat("price"));
					item.setOutDate(rs.getDate("out_date"));
					item.setOutQuantity(rs.getFloat("quantity"));
					item.setMoneyAmount(rs.getFloat("amount"));
					item.setOutTransportNo(rs.getString("out_transport_no"));
					
					String strCustomerOutTransportNo = rs.getString("customer_out_transport_no");
					String strOutTransportMode = rs.getString("out_transport_mode");
					String strOutTransportModeEn = strOutTransportMode;
					if ("海运".equals(strOutTransportMode.trim()))
						strOutTransportModeEn = "SEA";
					else if ("空运".equals(strOutTransportMode.trim()))
						strOutTransportModeEn = "AIR";
					else if ("海空联运".equals(strOutTransportMode.trim()))
						strOutTransportModeEn = "COMBINED";
					else if ("其他".equals(strOutTransportMode.trim()))
						strOutTransportModeEn = "SPECIAL";
					item.setShipmentRef(strCustomerOutTransportNo + " " + strOutTransportModeEn);	
					
					list.add(item);
				}
				return list;
			}
		};
		return (List<DeliveryRecordItem>) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
}