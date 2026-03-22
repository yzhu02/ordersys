/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-14
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.beans;

public class EmailSettingInfo {
	private String smtp;
	private String userName;
	private String password;
	private String from;
	
	public void setSmtp(String smtp) {
		this.smtp = smtp;
	}
	
	public String getSmtp() {
		return smtp;
	}
	
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String getUserName() {
		return userName;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setFrom(String from) {
		this.from = from;
	}
	
	public String getFrom() {
		return from;
	}
}
