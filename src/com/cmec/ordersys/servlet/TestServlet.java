package com.cmec.ordersys.servlet;

import java.io.*;
import java.sql.*;

import javax.naming.*;
import javax.servlet.http.*;
import javax.sql.*;

public class TestServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) {
		System.out.println("TestServlet doGet()");
		try {
			Context initCtx = new InitialContext();
			System.out.println("initCtx created");
			Context envCtx = (Context) initCtx.lookup("java:comp/env");
			System.out.println("envCtx lookuped");
			DataSource ds = (DataSource) envCtx.lookup("jdbc/ordersys");
			System.out.println("DataSource lookuped");
			Connection conn = ds.getConnection();
			System.out.println("getConnection() OK: " + conn);
			conn.close();
			System.out.println("close connection.");
			PrintWriter out = response.getWriter();
			out.println("<html><body>ok</body></html>");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
