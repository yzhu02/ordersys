package com.cmec.ordersys.servlet;

import java.io.*;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cmec.ordersys.beans.*;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.po.*;

public class SuppLoginServlet extends AbstractConnHttpServlet {

	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		String supplierNo = request.getParameter("supplierNo");
		String pwd = request.getParameter("supplierPassword");
		if (check(supplierNo, pwd)) {
			HttpSession session = request.getSession();
			session.setAttribute("supplierInfo", getSupplierInfo(supplierNo));
			if (POCommon.hasSupplierUnforecasted(supplierNo)) {
				session.setAttribute("hasSupplierUnforecasted", Boolean.valueOf("true"));
			}
			response.sendRedirect(getMainForwardTarget());
		} else {
			response.sendRedirect(getErrorForwardTarget());
		}
	}
	
	protected String getMainForwardTarget() {
		return "/ordersys/supp_main.jsp";
	}
	
	protected String getErrorForwardTarget() {
		return "/ordersys/login_error.html";
	}
	
	public boolean check(String supplierNo, final String pwd) {
		if (pwd == null) return false;
		String strQuery = "SELECT login_pwd FROM suppliers WHERE supplier_no='" + supplierNo + "'";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					String loginPwd = rs.getString("login_pwd").trim();
					if (loginPwd != null && pwd.equals(loginPwd)) {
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
	
	SupplierInfo getSupplierInfo(String supplierNo) {
		final SupplierInfo supplierInfo = new SupplierInfo(supplierNo);
		String strQuery = "SELECT * FROM suppliers WHERE supplier_no='" + supplierNo + "'";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					supplierInfo.setSupplierName(rs.getString("supplier_name"));
				}
				return supplierInfo;
			}
		};
		
		return (SupplierInfo) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
}
