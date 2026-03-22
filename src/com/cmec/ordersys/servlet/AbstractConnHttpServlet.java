package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.ConnectionFactory;
import com.cmec.ordersys.common.template.QueryCallback;

public abstract class AbstractConnHttpServlet extends HttpServlet {
//	protected Connection conn = null;
//	protected Statement st = null;
	
//	public void init() throws ServletException {
/*
		ServletConfig cfg = getServletConfig();
		String dbserver = cfg.getInitParameter("dbserver");
		if (dbserver == null || "".equals(dbserver.trim())) {
			dbserver = "localhost";
		}
		String suppuser = cfg.getInitParameter("username");
		if (suppuser == null || "".equals(suppuser.trim())) {
			suppuser = "ordersys_suppuser";
		}
		String supppassword = cfg.getInitParameter("password");
		if (supppassword == null || "".equals(supppassword.trim())) {
			supppassword = "ordersys_suppuser";
		}
		this.conn = ConnectionFactory.getConnection(dbserver, suppuser, supppassword);
		getServletContext().setAttribute("connection", conn);
		try {
			this.st = conn.createStatement();
		} catch (SQLException e) {
			e.printStackTrace();
		}
*/
//	}
	
//	public void init() throws ServletException {
//		//this.conn = (Connection) getServletContext().getAttribute("connection");
//		try {
//			this.conn = ConnectionFactory.getConnection();
//			this.st = conn.createStatement();
//		} catch (Exception e) {
//			getLogger().error(e);
//		}
//	}
	
	public boolean verify(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return false;
		}
		return true;
	}
	
//	public void destroy() {
//		try {
//			st.close();
//			conn.close();
//		} catch (Exception e) {
//			getLogger().error(e);
//		}
//	}
	
	protected Log getLogger() {
		return LogFactory.getLog(getClass());
	}
}
