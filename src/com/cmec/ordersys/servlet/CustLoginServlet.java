package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cmec.ordersys.beans.CustomerInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;

public class CustLoginServlet extends AbstractConnHttpServlet {

	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		String customerNo = request.getParameter("customerNo");
		String pwd = request.getParameter("customerPassword");
		if (check(customerNo, pwd)) {
			HttpSession session = request.getSession();
			session.setAttribute("customerInfo", getCustomerInfo(customerNo));
			response.sendRedirect("/ordersys/cust_main.jsp");
		} else {
			response.sendRedirect("/ordersys/login_error.html");
		}
	}
	
	public boolean check(String customerNo, final String pwd) {
		if (pwd == null) return false;
		String strQuery = "SELECT login_pwd FROM customers WHERE customer_no='" + customerNo + "'";
		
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
	
	CustomerInfo getCustomerInfo(String customerNo) {
		final CustomerInfo customerInfo = new CustomerInfo(customerNo);
		String strQuery = "SELECT * FROM customers WHERE customer_no='" + customerNo + "'";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					customerInfo.setCustomerName(rs.getString("customer_name"));
				}
				return customerInfo;
			}
		};
		
		return (CustomerInfo) JdbcTemplate.doQueryCallback(callback, strQuery);
	}
}
