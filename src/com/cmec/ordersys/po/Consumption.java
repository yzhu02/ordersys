package com.cmec.ordersys.po;

import java.io.*;
import java.sql.Date;

public class Consumption implements Serializable {
	private int parentProductId;
	private String parentProductNo;
	private String outTransportNo;
	private String customerOutTransportNo;
	private Date outDate;
	private String outTransportMode;
	private float parentQuantity;
	private float subQuantity;
	
	public int getParentProductId() {
		return parentProductId;
	}
	
	public void setParentProductId(int parentProductId) {
		this.parentProductId = parentProductId;
	}
	
	public String getParentProductNo() {
		return parentProductNo;
	}
	
	public void setParentProductNo(String parentProductNo) {
		this.parentProductNo = parentProductNo;
	}
	
	public String getOutTransportNo() {
		return outTransportNo;
	}
	
	public void setOutTransportNo(String outTransportNo) {
		this.outTransportNo = outTransportNo;
	}
	
	public String getCustomerOutTransportNo() {
		return customerOutTransportNo;
	}
	
	public void setCustomerOutTransportNo(String customerOutTransportNo) {
		this.customerOutTransportNo = customerOutTransportNo;
	}
	
	public Date getOutDate() {
		return outDate;
	}
	
	public void setOutDate(Date outDate) {
		this.outDate = outDate;
	}
	
	public String getOutTransportMode() {
		return outTransportMode;
	}
	
	public void setOutTransportMode(String outTransportMode) {
		this.outTransportMode = outTransportMode;
	}
	
	public float getParentQuantity() {
		return parentQuantity;
	}
	
	public void setParentQuantity(float parentQuantity) {
		this.parentQuantity = parentQuantity;
	}
	
	public float getSubQuantity() {
		return subQuantity;
	}
	
	public void setSubQuantity(float subQuantity) {
		this.subQuantity = subQuantity;
	}
}
