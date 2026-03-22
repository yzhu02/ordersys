package com.cmec.ordersys.common;

import java.sql.*;
import javax.naming.*;
import javax.sql.*;

public class ConnectionFactory {
/*
	private static Connection conn = null;
	
	public static synchronized Connection getConnection(String dbserver, String username, String password) {
		try {
			if (conn != null && !conn.isClosed()) {
				return conn;
			}
		} catch (SQLException e) {
		}
		
		String dburl = "jdbc:microsoft:sqlserver://" + dbserver + ":1433;databaseName=ForeignTrade";
		
		try {
			Class.forName("com.microsoft.jdbc.sqlserver.SQLServerDriver");
			conn = DriverManager.getConnection(dburl, username, password);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	
	protected void finalize() throws Throwable {
		conn.close();
	}
*/

	public static Connection getConnection() throws Exception {
		Context initCtx = new InitialContext();
		Context envCtx = (Context) initCtx.lookup("java:comp/env");
		DataSource ds = (DataSource) envCtx.lookup("jdbc/ordersys");
		Connection conn = ds.getConnection();
		return conn;
	}
}
