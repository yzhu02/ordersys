/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-29
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.common.template;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import com.cmec.ordersys.common.ConnectionFactory;

public class JdbcTemplate {
	public static Connection openConnection() {
		try {
			return ConnectionFactory.getConnection();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}
	
	public static void closeConnection(Connection conn) {
		try {
			if (conn != null) {
				conn.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static Object doQueryCallback(QueryCallback callback, String sql) {
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		try {
			conn = openConnection();
			st = conn.createStatement();
			rs = st.executeQuery(sql);
			return callback.execute(rs);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
			}
			
			try {
				if (st != null) {
					st.close();
				}
			} catch (SQLException e) {
			}
			
			closeConnection(conn);
		}
	}
	
	public static Object doQueryCallback(QueryCallback callback, String sql, Object[] paramValues) {
		if (paramValues == null || paramValues.length == 0) {
			return doQueryCallback(callback, sql);
		}
		
		Connection conn = null;
		PreparedStatement pst = null;
		ResultSet rs = null;
		try {
			conn = openConnection();
			pst = conn.prepareStatement(sql);
			setParams(pst, paramValues);
			rs = pst.executeQuery(sql);
			return callback.execute(rs);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		} finally {
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (SQLException e) {
			}
			
			try {
				if (pst != null) {
					pst.close();
				}
			} catch (SQLException e) {
			}
			
			closeConnection(conn);
		}
	}
	
	public static void doUpdate(String sql, Object[] paramValues) {
		Connection conn = null;
		PreparedStatement pst = null;
		try {
			conn = openConnection();
			pst = conn.prepareStatement(sql);
			setParams(pst, paramValues);
			pst.executeUpdate(sql);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pst != null) {
					pst.close();
				}
			} catch (SQLException e) {
			}
			
			closeConnection(conn);
		}
	}
	
	static void setParams(PreparedStatement pst, Object[] paramValues) throws SQLException {
		if (paramValues == null || paramValues.length == 0) {
			return;
		}
		
		for (int i=1; i<=paramValues.length; i++) {
			Object x = paramValues[i - 1];
			if (x.getClass() == String.class) {
				pst.setString(i, (String) x);
			} else if (x.getClass() == Long.class) {
				pst.setLong(i, (Long) x);
			} else if (x.getClass() == Integer.class) {
				pst.setInt(i, (Integer) x);
			} else if (x.getClass() == Short.class) {
				pst.setShort(i, (Short) x);
			} else if (x.getClass() == Byte.class) {
				pst.setByte(i, (Byte) x);
			} else if (x.getClass() == Double.class) {
				pst.setDouble(i, (Double) x);
			} else if (x.getClass() == Float.class) {
				pst.setFloat(i, (Float) x);
			} else if (x.getClass() == BigDecimal.class) {
				pst.setBigDecimal(i, (BigDecimal) x);
			} else if (x.getClass() == Boolean.class) {
				pst.setBoolean(i, (Boolean) x);
			} else if (x.getClass() == java.sql.Date.class) {
				pst.setDate(i, (java.sql.Date) x);
			} else if (x.getClass() == Date.class) {
				pst.setDate(i, new java.sql.Date(((Date) x).getTime()));
			} else {
				throw new RuntimeException("unkonwn parameter type");
			}
		}
	}
}
