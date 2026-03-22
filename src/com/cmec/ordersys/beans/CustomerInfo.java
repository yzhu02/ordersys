package com.cmec.ordersys.beans;

import java.io.*;

public class CustomerInfo implements Serializable {
	private String customerNo;
	private String customerName;
	
	public CustomerInfo(String customerNo) {
		this.customerNo = customerNo;
	}
	
	public String getCustomerNo() {
		return customerNo;
	}
	
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public String getCustomerName() {
		return customerName;
	}
}
