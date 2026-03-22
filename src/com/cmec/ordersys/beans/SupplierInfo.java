package com.cmec.ordersys.beans;

import java.io.*;

public class SupplierInfo implements Serializable {
	private String supplierNo;
	private String supplierName;
	
	public SupplierInfo(String supplierNo) {
		this.supplierNo = supplierNo;
	}
	
	public String getSupplierNo() {
		return supplierNo;
	}
	
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	
	public String getSupplierName() {
		return supplierName;
	}
}
