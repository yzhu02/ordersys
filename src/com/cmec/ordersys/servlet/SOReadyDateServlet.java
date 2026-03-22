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
import com.cmec.ordersys.so.ReadyDateItem;

public class SOReadyDateServlet extends AbstractConnHttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		CustomerInfo custInfo = (CustomerInfo) session.getAttribute("customerInfo");
		if (custInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		List<ReadyDateItem> readyDateItemList = getReadyDateItemList(custInfo.getCustomerNo());
		session.setAttribute("readyDateItemList", readyDateItemList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/so_ready_date_result.jsp");
		dispatcher.forward(request, response);
	}
	
	List<ReadyDateItem> getReadyDateItemList(String customerNo) {
		final List<ReadyDateItem> list = new ArrayList<ReadyDateItem>();
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT a.*, b.ready_date, b.remark, so.order_date ")
		.append("FROM ( ")
		.append("	SELECT TOP 100 PERCENT ")
		.append("		t.detail_id, ")
		.append("		t.order_no, ")
		.append("		t.product_id, ")
		.append("		p.product_no, ")
		.append("		p.version_no, ")
		.append("		t.price, ")
		.append("		convert(char(10), t.delivery_date, 120) 'delivery_date', ")
		.append("		CASE ")
		.append("		WHEN t.detail_id=1 ")
		.append("			THEN ( ")
		.append("				SELECT sum(sd.quantity) ")
		.append("				FROM export_order_detail AS sd ")
		.append("				JOIN export_orders AS so ON so.order_no=sd.order_no ")
		.append("				WHERE sd.order_no=t.order_no AND sd.product_id=t.product_id AND sd.detail_id<=t.detail_id ")
		.append("				AND (so.disused IS NULL OR so.disused<>1) ")
		.append("			) ")
		.append("			- ( ")
		.append("				SELECT isnull(sum(od.quantity),0) ")
		.append("				FROM out_transport_detail AS od ")
		.append("				JOIN out_transport AS o ON o.out_transport_no=od.out_transport_no ")
		.append("				WHERE od.order_no=t.order_no AND od.product_id=t.product_id ")
		.append("				AND (o.disused IS NULL OR o.disused<>1) ")
		.append("				AND o.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ")
		.append("			) ")
		.append(" ")
		.append("			ELSE ")
		.append("			CASE ")
		.append("			WHEN ( ")
		.append("				SELECT sum(sd.quantity) ")
		.append("				FROM export_order_detail AS sd ")
		.append("				JOIN export_orders AS so ON so.order_no=sd.order_no ")
		.append("				WHERE sd.order_no=t.order_no AND sd.product_id=t.product_id AND sd.detail_id<=t.detail_id-1 ")
		.append("				AND (so.disused IS NULL OR so.disused<>1) ")
		.append("			) > ( ")
		.append("				SELECT isnull(sum(od.quantity),0) ")
		.append("				FROM out_transport_detail AS od ")
		.append("				JOIN out_transport AS o ON o.out_transport_no=od.out_transport_no ")
		.append("				WHERE od.order_no=t.order_no AND od.product_id=t.product_id ")
		.append("				AND (o.disused IS NULL OR o.disused<>1) ")
		.append("				AND o.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ")
		.append("			) ")
		.append("				THEN t.quantity ")
		.append("				ELSE ( ")
		.append("					SELECT sum(sd.quantity) ")
		.append("					FROM export_order_detail AS sd ")
		.append("					JOIN export_orders AS so ON so.order_no=sd.order_no ")
		.append("					WHERE sd.order_no=t.order_no AND product_id=t.product_id AND detail_id<=t.detail_id ")
		.append("					AND (so.disused IS NULL OR so.disused<>1) ")
		.append("				) - ( ")
		.append("					SELECT isnull(sum(od.quantity),0) ")
		.append("					FROM out_transport_detail AS od ")
		.append("					JOIN out_transport AS o ON o.out_transport_no=od.out_transport_no ")
		.append("					WHERE od.order_no=t.order_no AND od.product_id=t.product_id ")
		.append("					AND (o.disused IS NULL OR o.disused<>1) ")
		.append("					AND o.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ")
		.append("				) ")
		.append("			END ")
		.append("		END AS 'quantity' ")
		.append("	FROM export_order_detail t ")
		.append("	JOIN products AS p ON p.product_id=t.product_id ")
		.append("        ORDER BY t.order_no, t.delivery_date ")
		.append(") AS a ")
		.append("JOIN export_orders AS so ON so.order_no=a.order_no ")
		.append("LEFT JOIN export_order_ready_date AS b ON b.detail_id=a.detail_id ")
		.append("WHERE quantity > 0 ")
		.append("AND so.customer_no='").append(customerNo).append("' ");

		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					ReadyDateItem item = new ReadyDateItem();
					item.setOrderNo(rs.getString("order_no"));
					item.setOrderDate(rs.getDate("order_date"));
					item.setProductNo(rs.getString("product_no"));
					item.setVersionNo(rs.getString("version_no"));
					item.setDeliveryDate(rs.getString("delivery_date"));
					item.setQuantity(rs.getDouble("quantity"));
					item.setReadyDate(rs.getDate("ready_date"));
					
					list.add(item);
				}
				return list;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);
		
		return list;
	}
}
