package com.cmec.ordersys.data;

import java.io.*;
import java.sql.Date;

public class StorehouseEntry extends DataObject implements Serializable {
	private Product product;
	private float quantity;
	private PurchaseOrder purchaseOrder;
	private Date entryDate;
	
	public StorehouseEntry(int id) {
		super(id);
	}
	
	public Product getProduct() {
		return product;
	}
	
	public void setProduct(Product product) {
		this.product = product;
	}
	
	public float getQuantity() {
		return quantity;
	}
	
	public void setQuantity(float quantity) {
		this.quantity = quantity;
	}
	
	public PurchaseOrder getPurchaseOrder() {
		return purchaseOrder;
	}
	
	public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
		this.purchaseOrder = purchaseOrder;
	}
	
	public Date getEntryDate() {
		return entryDate;
	}
	
	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}
}
