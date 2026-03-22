package com.cmec.ordersys.so;

import java.io.*;

public class StockingComponent implements Serializable {
	private String productNo;
	private String versionNo;
	private String productNameEn;
	private double quantity;
	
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
	
	public String getProductNameEn() {
		return productNameEn;
	}
	
	public void setProductNameEn(String productNameEn) {
		this.productNameEn = productNameEn;
	}
	
	public double getQuantity() {
		return quantity;
	}
	
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
}
