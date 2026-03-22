package com.cmec.ordersys.po;

import java.io.*;
import java.sql.Date;

public class PurchaseOrderDetail implements Serializable {
	public static final int STATUS_CMEC_UNCONFIRMED	= 0;
	public static final int STATUS_CMEC_ACKED		= 1;
	public static final int STATUS_CMEC_REJECTED	= 2;
	
	private String purchaseOrderNo;
	private Date orderDate;
	
	private int detailId;
	private int productId;
	private String productNo;
	private String versionNo;
	private String productName;
	private double price;
	private Date deliveryDate;
	private Date suppForecastDate;
	private Date suppConfirmDate;
	private int status;
	private float reqQuantity;
	private float residualQuantity;
	
	private String suppForecastRemark;
	private String forecastFeedbackRemark;
	
	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}
	
	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}
	
	public void setProductId(int productId) {
		this.productId = productId;
	}
	
	public int getProductId() {
		return productId;
	}
	
	public void setProductNo(String productNo) {
		this.productNo = productNo;
	}
	
	public String getProductNo() {
		return productNo;
	}
	
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}
	
	public String getVersionNo() {
		return versionNo;
	}
	
	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public String getProductName() {
		return productName;
	}
	
	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	public void setReqQuantity(float reqQuantity) {
		this.reqQuantity = reqQuantity;
	}
	
	public float getReqQuantity() {
		return reqQuantity;
	}

	public void setResidualQuantity(float residualQuantity) {
		this.residualQuantity = residualQuantity;
	}
	
	public float getResidualQuantity() {
		return residualQuantity;
	}
	
	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	
	public Date getDeliveryDate() {
		return deliveryDate;
	}
	
	public void setDetailId(int detailId) {
		this.detailId = detailId;
	}
	
	public int getDetailId() {
		return detailId;
	}
	
	public void setSuppForecastDate(Date suppForecastDate) {
		this.suppForecastDate = suppForecastDate;
	}
	
	public Date getSuppForecastDate() {
		return suppForecastDate;
	}
	
	public void setSuppConfirmDate(Date suppConfirmDate) {
		this.suppConfirmDate = suppConfirmDate;
	}
	
	public Date getSuppConfirmDate() {
		return suppConfirmDate;
	}
	
	public void setStatus(int status) {
		this.status = status;
	}
	
	public int getStatus() {
		return status;
	}
	
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	
	public Date getOrderDate() {
		return orderDate;
	}
	
	public String getForecastFeedbackRemark() {
		return forecastFeedbackRemark;
	}
	public void setForecastFeedbackRemark(String forecastFeedbackRemark) {
		this.forecastFeedbackRemark = forecastFeedbackRemark;
	}
	public String getSuppForecastRemark() {
		return suppForecastRemark;
	}
	public void setSuppForecastRemark(String suppForecastRemark) {
		this.suppForecastRemark = suppForecastRemark;
	}
	
	public String getStatusText() {
		switch (getStatus()) {
		case STATUS_CMEC_ACKED:
			return "Í¬Òâ";
		case STATUS_CMEC_REJECTED:
			return "¾Ü¾ø";
		default:
			return "Î´Öª";
		}
	}
	
	public String getEnStatusText() {
		switch (getStatus()) {
		case STATUS_CMEC_ACKED:
			return "ACKED";
		case STATUS_CMEC_REJECTED:
			return "REJECTED";
		default:
			return "UNKNOWN";
		}
	}
}