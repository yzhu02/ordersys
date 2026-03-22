package com.cmec.ordersys.data;

import java.io.*;

public class PurchaseOrder implements Serializable {
	private String orderNo;
	
	public PurchaseOrder(String orderNo) {
		this.orderNo = orderNo;
	}
	
	public String getOrderNo() {
		return orderNo;
	}
}
