package com.cmec.ordersys.servlet;

import java.io.*;
import java.util.*;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cmec.ordersys.OrderSysConstants;
import com.cmec.ordersys.beans.*;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.po.*;
import com.cmec.ordersys.data.*;

public class PullInAndConsumptionServlet extends AbstractConnHttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		String productNo = request.getParameter("productNo");
		if (productNo == null || "".equals(productNo.trim())) {
			response.sendRedirect("/ordersys/miss_input_product.html");
		}
		
		List<StorehouseEntry> productPullInList = getProductPullInList(suppInfo.getSupplierNo(), productNo);
		session.setAttribute("productPullInList", productPullInList);
		List<Consumption> productConsumptionList = getProductConsumptionList(suppInfo.getSupplierNo(), productNo);
		session.setAttribute("productConsumptionList", productConsumptionList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/pullin_consumption_result.jsp");
		dispatcher.forward(request, response);
	}
	
	List<StorehouseEntry> getProductPullInList(String supplierNo, String productNo) {
		final List<StorehouseEntry> list = new ArrayList<StorehouseEntry>();
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT a.entry_id,product_id,a.entry_date,a.quantity,a.purchase_order_no ")
		.append("FROM storehouse_entry AS a ")
		.append("JOIN purchase_orders AS b ON b.order_no=a.purchase_order_no ")
		.append("WHERE a.product_id=(SELECT product_id FROM products ")
		.append("WHERE product_no='").append(productNo).append("') ")
		.append("AND b.supplier_no='").append(supplierNo).append("' ");
		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					StorehouseEntry se = new StorehouseEntry(rs.getInt("entry_id"));
					Product product = new Product(rs.getInt("product_id"));
					//product.setProductNo(rs.getString("product_no"));
					//product.setVersionNo(rs.getString("version_no"));
					//product.setProductName(rs.getString("product_name"));
					//product.setProductEnName(rs.getString("product_en_name"));
					PurchaseOrder purchaseOrder = new PurchaseOrder(rs.getString("purchase_order_no"));
					se.setProduct(product);
					se.setPurchaseOrder(purchaseOrder);
					se.setQuantity(rs.getFloat("quantity"));
					se.setEntryDate(rs.getDate("entry_date"));
					list.add(se);
				}
				return list;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);
		
		return list;
	}
	
	List<Consumption> getProductConsumptionList(String supplierNo, String productNo) {
		final List<Consumption> list = new ArrayList<Consumption>();
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT ")
		.append("a.product_id AS parent_product_id, ")
		.append("c.product_no AS parent_product_no, ")
		.append("b.out_transport_no, ")
		.append("b.customer_out_transport_no, ")
		.append("b.out_date, ")
		.append("b.out_transport_mode, ")
		.append("a.quantity AS parent_quantity, ")
		.append("a.quantity * d.sub_product_quantity AS sub_quantity ")
		.append("FROM out_transport_detail AS a ")
		.append("JOIN out_transport AS b ON b.out_transport_no=a.out_transport_no ")
		.append("JOIN products AS c ON c.product_id=a.product_id ")
		.append("JOIN bom AS d ON d.product_id=a.product_id ")
		.append("WHERE (b.disused IS NULL OR b.disused<>1) ")
		.append("AND d.sub_product_id=(SELECT product_id FROM products WHERE product_no='").append(productNo).append("') ")
		.append("AND b.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ");
		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					Consumption consumption = new Consumption();
					consumption.setParentProductId(rs.getInt("parent_product_id"));
					consumption.setParentProductNo(rs.getString("parent_product_no"));
					consumption.setOutTransportNo(rs.getString("out_transport_no"));
					consumption.setCustomerOutTransportNo(rs.getString("customer_out_transport_no"));
					consumption.setOutDate(rs.getDate("out_date"));
					consumption.setOutTransportMode(rs.getString("out_transport_mode"));
					consumption.setParentQuantity(rs.getFloat("parent_quantity"));
					consumption.setSubQuantity(rs.getFloat("sub_quantity"));
					list.add(consumption);
				}
				return list;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);

		return list;
	}
}
