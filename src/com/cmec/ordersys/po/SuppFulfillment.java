package com.cmec.ordersys.po;

import java.io.*;
import java.util.*;
import com.cmec.ordersys.beans.DateQuantityVal;

public class SuppFulfillment implements Serializable, Comparable<SuppFulfillment> {
	private List<PurchaseOrderDetail> purchaseOrderDetailList;
	private List<DateQuantityVal> storehouseEntryDateQuantityList;
	
	private PODDeliDatePreComparator comparator = new PODDeliDatePreComparator();
	
	public List<PurchaseOrderDetail> getPurchaseOrderDetailList() {
		return purchaseOrderDetailList;
	}
	
	public void setPurchaseOrderDetailList(List<PurchaseOrderDetail> purchaseOrderDetailList) {
		this.purchaseOrderDetailList = purchaseOrderDetailList;
	}
	
	public List<DateQuantityVal> getStorehouseEntryDateQuantityList() {
		return storehouseEntryDateQuantityList;
	}
	
	public void setStorehouseEntryDateQuantityList(List<DateQuantityVal> storehouseEntryDateQuantityList) {
		this.storehouseEntryDateQuantityList = storehouseEntryDateQuantityList;
	}
	
	public int compareTo(SuppFulfillment another) {
		PurchaseOrderDetail thisPOD = this.getPurchaseOrderDetailList().get(0);
		PurchaseOrderDetail anotherPOD = another.getPurchaseOrderDetailList().get(0);
		return comparator.compare(thisPOD, anotherPOD);
	}
}
