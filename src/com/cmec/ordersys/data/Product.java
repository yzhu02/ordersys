package com.cmec.ordersys.data;

import java.io.*;

public class Product extends DataObject implements Serializable {
	private String productNo;
	private String versionNo;
	private String productName;
	private String productEnName;
	
	public Product(int id) {
		super(id);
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
	
	public String getProductName() {
		return productName;
	}
	
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public String getProductEnName() {
		return productEnName;
	}
	
	public void setProductEnName(String productEnName) {
		this.productEnName = productEnName;
	}
}
