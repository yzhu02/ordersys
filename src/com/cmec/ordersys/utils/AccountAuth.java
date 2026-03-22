/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-21
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.utils;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.commons.lang.StringUtils;

import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;

public class AccountAuth {
	public static boolean isValid(String userName, final String pwd) {
		String strQuery	= "SELECT password FROM users WHERE user_name=? ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					String pwdValue = StringUtils.trim(rs.getString("password"));
					if (pwdValue != null) {
						return pwdValue.equals(pwd);
					}
				}
				return Boolean.FALSE;
			}
		};
		
		return (Boolean) JdbcTemplate.doQueryCallback(callback, strQuery, new String[] {userName});
	}
}
