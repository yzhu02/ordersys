package com.cmec.ordersys.beans;

import java.io.Serializable;

public class OrderProductKey implements Serializable, Comparable<OrderProductKey> {
	private String orderNo;
	private int productId;
	
	public OrderProductKey(String orderNo, int productId) {
		this.orderNo = orderNo;
		this.productId = productId;
	}
	
	public String getOrderNo() {
		return orderNo;
	}
	
	public int getProductId() {
		return productId;
	}
	
	public int compareTo(OrderProductKey k) {
		int orderCompareResult = this.getOrderNo().compareTo(k.getOrderNo());
		if (orderCompareResult != 0) {
			return orderCompareResult;
		} else {
			return Integer.valueOf(this.getProductId()).compareTo(Integer.valueOf(k.getProductId()));
		}
	}
	
	public boolean equals(Object obj) {
		if (obj == null) return false;
		if (!(obj instanceof OrderProductKey)) return false;
		OrderProductKey k = (OrderProductKey) obj;
		return this.getOrderNo().equals(k.getOrderNo()) && this.getProductId() == k.getProductId();
	}
	
	public int hashCode() {
		return (getOrderNo() + String.valueOf(getProductId())).hashCode();
	}
}
