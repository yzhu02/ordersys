package com.cmec.ordersys.servlet;

import java.io.*;
import java.util.*;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cmec.ordersys.OrderSysConstants;
import com.cmec.ordersys.beans.CustomerInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.so.OpenPaymentItem;

public class OpenPaymentListServlet extends AbstractConnHttpServlet {
	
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
		List<OpenPaymentItem> openPaymentList = getOpenPaymentList(custInfo.getCustomerNo(), outDateFrom, outDateEnd);
		session.setAttribute("openPaymentList", openPaymentList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/open_payment_result.jsp");
		dispatcher.forward(request, response);
	}
	
	List<OpenPaymentItem> getOpenPaymentList(String customerNo, String outDateFrom, String outDateEnd) {
		final List<OpenPaymentItem> list = new ArrayList<OpenPaymentItem>();
		
		String strQuery = buildSqlOfNormalInvoice(customerNo, outDateFrom, outDateEnd);
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					OpenPaymentItem item = new OpenPaymentItem();
					item.setOrderDate(rs.getDate("order_date"));
					item.setCustomerName(rs.getString("customer_name"));
					item.setCustomerOrderNo(rs.getString("customer_order_no"));
					item.setExportOrderNo(rs.getString("order_no"));
					item.setProductNo(rs.getString("product_no"));
					item.setVersionNo(rs.getString("version_no"));
					item.setPrice(rs.getFloat("price"));
					item.setOutDate(rs.getDate("out_date"));
					item.setRemnantQuantity(rs.getFloat("remnant_quantity"));
					item.setRemnantAmount(rs.getDouble("remnant_amount"));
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
		
		JdbcTemplate.doQueryCallback(callback, strQuery);
		
		String strQry2 = buildSqlOfSpecialInvoice(customerNo, outDateFrom, outDateEnd);
		QueryCallback callback2 = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					OpenPaymentItem item = new OpenPaymentItem();
					item.setCustomerName(rs.getString("customer_name"));
					item.setProductNo(rs.getString("subject"));
					item.setPrice(rs.getFloat("price"));
					item.setOutDate(rs.getDate("invoice_date"));
					item.setRemnantQuantity(rs.getFloat("remnant_quantity"));
					item.setRemnantAmount(rs.getDouble("remnant_amount"));
					item.setOutTransportNo(rs.getString("special_invoice_no"));
					String strCustomerOutTransportNo = rs.getString("customer_invoice_no");
					String strOutTransportMode = rs.getString("transport_mode");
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
		
		JdbcTemplate.doQueryCallback(callback2, strQry2);
		
		return list;
	}
	
	private String buildSqlOfNormalInvoice(String customerNo, String outDateFrom, String outDateEnd) {
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT ")
		.append("	e.order_date, ")
		.append("	a.order_no, ")
		.append("	p.product_no, ")
		.append("	p.version_no, ")
		.append("	c.price, ")
		.append("	t.out_date, ")
		.append("	ISNULL(a.out_quantity,0) - ISNULL(b.gathering_quantity,0) AS remnant_quantity, ")
		.append("	t.customer_out_transport_no, t.out_transport_mode, ")
		.append("	ISNULL(c.price,0) * (ISNULL(a.out_quantity,0) - ISNULL(b.gathering_quantity,0)) AS remnant_amount, ")
		.append("	a.out_transport_no, ")
		.append("	f.customer_name, ")
		.append("	e.customer_order_no ")
		.append("FROM ( ")
		.append("	SELECT out_transport_no,order_no,product_id,SUM(ISNULL(quantity,0)) AS out_quantity ")
		.append("	FROM out_transport_detail ")
		.append("	GROUP BY out_transport_no,order_no,product_id ")
		.append(") AS a ")
		.append("LEFT JOIN ( ")
		.append("	SELECT out_transport_no,export_order_no,product_id,SUM(ISNULL(gathering_quantity,0)) AS gathering_quantity ")
		.append("	FROM gathering_detail ")
		.append("	GROUP BY out_transport_no,export_order_no,product_id ")
		.append(") AS b ON a.out_transport_no=b.out_transport_no AND a.order_no=b.export_order_no AND a.product_id=b.product_id ")
		.append("LEFT JOIN ( ")
		.append("	SELECT order_no,product_id,AVG(price) AS price ")
		.append("	FROM export_order_detail ")
		.append("	GROUP BY order_no,product_id ")
		.append(") AS c ON a.order_no=c.order_no AND a.product_id=c.product_id ")
		.append("JOIN products AS p ON a.product_id=p.product_id ")
		.append("JOIN export_orders AS e ON e.order_no=a.order_no ")
		.append("JOIN out_transport AS t ON t.out_transport_no=a.out_transport_no ")
		.append("JOIN customers AS f ON f.customer_no=e.customer_no ")
		.append("WHERE t.customer_no='").append(customerNo).append("' ");
		if (outDateFrom != null && !"".equals(outDateFrom.trim())) {
			strBuf.append("AND (t.out_date>='").append(outDateFrom).append("' ");
		}
		if (outDateEnd != null && !"".equals(outDateEnd.trim())) {
			strBuf.append("AND t.out_date<='").append(outDateEnd).append("') ");
		}
		strBuf.append("	AND (t.disused IS NULL OR t.disused<>1) ");
		strBuf.append("	AND (e.disused IS NULL OR e.disused<>1) ");
		strBuf.append("	AND ISNULL(a.out_quantity,0) - ISNULL(b.gathering_quantity,0) > 0 ");
		strBuf.append("	AND t.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ");
		strBuf.append("ORDER BY a.out_transport_no, a.order_no, p.product_no, p.version_no ");

		String strQuery = strBuf.toString();
		return strQuery;
	}
	
	private String buildSqlOfSpecialInvoice(String customerNo, String outDateFrom, String outDateEnd) {
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT ")
//		.append("		'--' AS order_date, ")
//		.append("		'--' AS order_no, ")
		.append("		b.subject, ")
//		.append("		'--' AS version_no, ")
		.append("		b.price, ")
		.append("		a.invoice_date, ")
		.append("		ISNULL(b.quantity,0) AS remnant_quantity, ")
		.append("		a.customer_invoice_no, ")
		.append("		a.transport_mode, ")
		.append("		ISNULL(b.price,0) * ISNULL(b.quantity,0) AS remnant_amount, ")
		.append("		a.special_invoice_no, ")
		.append("		c.customer_name ")
//		.append("		'--' AS customer_order_no ")
		.append("	FROM special_invoice AS a ")
		.append("	JOIN special_invoice_detail AS b ON b.special_invoice_no=a.special_invoice_no ")
		.append("	JOIN customers AS c ON c.customer_no=a.customer_no ")
		.append("	WHERE a.customer_no='").append(customerNo).append("' ");
		if (outDateFrom != null && !"".equals(outDateFrom.trim())) {
			strBuf.append("AND (a.invoice_date>='").append(outDateFrom).append("' ");
		}
		if (outDateEnd != null && !"".equals(outDateEnd.trim())) {
			strBuf.append("AND a.invoice_date<='").append(outDateEnd).append("') ");
		}
		strBuf.append("	AND (a.disused IS NULL OR a.disused<>1) ");
		strBuf.append("	AND a.special_invoice_no NOT IN (SELECT special_invoice_no FROM gathering_detail_special) ");
		
		return strBuf.toString();
	}
}
