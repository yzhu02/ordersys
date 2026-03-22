/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-13
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.cmec.ordersys.beans.EmailSettingInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;

public class OrdersysQry {
	
	public static String getPoUserName(String purchaseOrderNo) throws SQLException {
		String strQuery	= "SELECT order_sender FROM purchase_orders WHERE order_no=? ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					String userName = rs.getString("order_sender");
					if (userName != null) {
						return userName.trim();
					}
				}
				return null;
			}
		};
		
		return (String) JdbcTemplate.doQueryCallback(callback, strQuery, new String[] {purchaseOrderNo});
	}
	
	public static String getUserEmailAddr(String userName)
	throws SQLException {
		String strQuery	= "SELECT email FROM users WHERE user_name=? ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					String email = rs.getString("email");
					List<String> mailList = StrUtils.toList(email, ",");
					if (mailList != null) {
						for (String mail : mailList) {
							if (mail.toLowerCase().indexOf("@exmek") != -1) {
								return mail;
							}
						}
						return mailList.get(0);
					}
				}
				return null;
			}
		};
		
		return (String) JdbcTemplate.doQueryCallback(callback, strQuery, new String[] {userName});
	}

	public static EmailSettingInfo getUserEmailSettingInfo(final String userName) {
		String sql = "SELECT * FROM personal_config WHERE user_name=? ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				EmailSettingInfo result = new EmailSettingInfo();
				result.setUserName(userName);
				
				String paraName, paraValue;
				while (rs.next()) {
					paraName = rs.getString("para_name");
					paraValue = rs.getString("para_value");
					if ("_mail_smtp".equals(paraName)) {
						result.setSmtp(paraValue);
					} else if ("_mail_pwd".equals(paraName)) {
						result.setPassword(paraValue);
					} else if ("_mail_from".equals(paraName)) {
						result.setFrom(paraValue);
					}
				}
				
				return result;
			}
		};
		
		return (EmailSettingInfo) JdbcTemplate.doQueryCallback(callback, sql, new String[] {userName});
	}

	public static String getSupplierEmailAddr(String supplierNo)
	throws SQLException {
		String sql = "SELECT * FROM suppliers WHERE supplier_no=? ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				String result = "";
				if (rs.next()) {
					result = rs.getString("e_mail");
				}
				return result;
			}
		};
		
		return (String) JdbcTemplate.doQueryCallback(callback, sql, new String[] {supplierNo});
	}

	public static String getSoUserEmailAddrByPoNo(String purchaseOrderNo)
	throws SQLException {
		//TODO
		return null;
	}
}
