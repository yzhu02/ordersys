package com.cmec.ordersys.so;

import java.io.*;
import java.sql.*;

public class BaseDeliveryRecordItem implements Serializable {
	private Date orderDate;
	private String customerName;
	private String customerOrderNo;
	private String exportOrderNo;
	private String productNo;
	private String versionNo;
	private float price;
	private Date outDate;
	private String shipmentRef;
	private String outTransportNo;
	
	public Date getOrderDate() {
		return orderDate;
	}
	
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public String getCustomerOrderNo() {
		return customerOrderNo;
	}
	
	public void setCustomerOrderNo(String customerOrderNo) {
		this.customerOrderNo = customerOrderNo;
	}
	
	public String getExportOrderNo() {
		return exportOrderNo;
	}
	
	public void setExportOrderNo(String exportOrderNo) {
		this.exportOrderNo = exportOrderNo;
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
	
	public float getPrice() {
		return price;
	}
	
	public void setPrice(float price) {
		this.price = price;
	}
	
	public Date getOutDate() {
		return outDate;
	}
	
	public void setOutDate(Date outDate) {
		this.outDate = outDate;
	}
	
	public String getShipmentRef() {
		return shipmentRef;
	}
	
	public void setShipmentRef(String shipmentRef) {
		this.shipmentRef = shipmentRef;
	}
	
	public String getOutTransportNo() {
		return outTransportNo;
	}
	
	public void setOutTransportNo(String outTransportNo) {
		this.outTransportNo = outTransportNo;
	}
}
