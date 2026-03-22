package com.cmec.ordersys.so;

import java.io.*;
import java.sql.Date;

public class ReadyDateItem implements Serializable {
	private String orderNo;
	private Date orderDate;
	private String productNo;
	private String versionNo;
	private String deliveryDate;
	private double quantity;
	private Date readyDate;
	
	public String getOrderNo() {
		return orderNo;
	}
	
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	
	public Date getOrderDate() {
		return orderDate;
	}
	
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	
	public String getProductNo() {
		return productNo;
	}
	
	public void setProductNo(String productNo) {
		this.productNo = productNo;
	}
	
	public String getVersionNo() {
		return versionNo;
	}
	
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}
	
	public String getDeliveryDate() {
		return deliveryDate;
	}
	
	public void setDeliveryDate(String deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	
	public double getQuantity() {
		return quantity;
	}
	
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	
	public Date getReadyDate() {
		return readyDate;
	}
	
	public void setReadyDate(Date readyDate) {
		this.readyDate = readyDate;
	}
}
