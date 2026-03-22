package com.cmec.ordersys.servlet;

import java.io.*;
import java.util.*;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.data.StorehouseEntry;
import com.cmec.ordersys.data.Product;
import com.cmec.ordersys.data.PurchaseOrder;

public class PullInHisServlet extends AbstractConnHttpServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		String entryDateFrom = request.getParameter("fromDate");
		String entryDateEnd = request.getParameter("endDate");
		List<StorehouseEntry> pullInHisList = getStorehouseEntryList(suppInfo.getSupplierNo(), entryDateFrom, entryDateEnd);
		session.setAttribute("pullInHisList", pullInHisList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(getForwardTarget());
		dispatcher.forward(request, response);
	}
	
	protected String getForwardTarget() {
		return "/pullin_his_result.jsp";
	}
	
	List<StorehouseEntry> getStorehouseEntryList(String supplierNo, String entryDateFrom, String entryDateEnd) {
		final List<StorehouseEntry> list = new ArrayList<StorehouseEntry>();
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT ")
		.append("a.entry_id, ")
		.append("a.purchase_order_no, ")
		.append("a.product_id, ")
		.append("p.product_no, ")
		.append("p.version_no, ")
		.append("p.product_name, ")
		.append("p.product_en_name, ")
		.append("a.quantity, ")
		.append("a.entry_date ")
		.append("FROM storehouse_entry AS a ")
		.append("JOIN purchase_orders AS b ON b.order_no=a.purchase_order_no ")
		.append("JOIN products AS p ON p.product_id=a.product_id ")
		.append("WHERE (b.disused IS NULL OR b.disused<>1) ")
		.append("AND b.supplier_no='").append(supplierNo).append("' ");
		if (entryDateFrom != null && !"".equals(entryDateFrom.trim())) {
			strBuf.append("AND a.entry_date>='").append(entryDateFrom).append("' ");
		}
		if (entryDateEnd != null && !"".equals(entryDateEnd.trim())) {
			strBuf.append("AND a.entry_date<='").append(entryDateEnd).append("' ");
		}
		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					StorehouseEntry se = new StorehouseEntry(rs.getInt("entry_id"));
					Product product = new Product(rs.getInt("product_id"));
					product.setProductNo(rs.getString("product_no"));
					product.setVersionNo(rs.getString("version_no"));
					product.setProductName(rs.getString("product_name"));
					product.setProductEnName(rs.getString("product_en_name"));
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
}
