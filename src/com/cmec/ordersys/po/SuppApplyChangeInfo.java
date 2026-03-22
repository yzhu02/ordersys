/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-20
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.po;

import java.io.Serializable;
import java.util.Date;

public class SuppApplyChangeInfo implements Serializable {
	private long uid;
	private String purchaseOrderNo;
	private Date orderDate;
	private long detailId;
	private String productNo;
	private String versionNo;
	private double residualQuantity;
	private Date deliveryDate;
	private Date suppForecastDate;
	private String suppForecastRemark;
	private Date suppApplyDate;
	
	private String userName;
	
	private String supplierNo;
	private String supplierName;
	
	public Date getDeliveryDate() {
		return deliveryDate;
	}
	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}
	public long getDetailId() {
		return detailId;
	}
	public void setDetailId(long detailId) {
		this.detailId = detailId;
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
	public String getPurchaseOrderNo() {
		return purchaseOrderNo;
	}
	public void setPurchaseOrderNo(String purchaseOrderNo) {
		this.purchaseOrderNo = purchaseOrderNo;
	}
	public double getResidualQuantity() {
		return residualQuantity;
	}
	public void setResidualQuantity(double residualQuantity) {
		this.residualQuantity = residualQuantity;
	}
	public Date getSuppApplyDate() {
		return suppApplyDate;
	}
	public void setSuppApplyDate(Date suppApplyDate) {
		this.suppApplyDate = suppApplyDate;
	}
	public Date getSuppForecastDate() {
		return suppForecastDate;
	}
	public void setSuppForecastDate(Date suppForecastDate) {
		this.suppForecastDate = suppForecastDate;
	}
	public String getSuppForecastRemark() {
		return suppForecastRemark;
	}
	public void setSuppForecastRemark(String suppForecastRemark) {
		this.suppForecastRemark = suppForecastRemark;
	}
	public long getUid() {
		return uid;
	}
	public void setUid(long uid) {
		this.uid = uid;
	}
	public String getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String getSupplierNo() {
		return supplierNo;
	}
	public void setSupplierNo(String supplierNo) {
		this.supplierNo = supplierNo;
	}
	
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
}
