package com.cmec.ordersys.beans;

import java.io.*;
import java.sql.Date;

public class BomInfo implements Serializable, Comparable<BomInfo> {
	private int parentProductId;
	private String parentProductNo;
	private String parentVersionNo;
	private String parentProductName;
	
	private int childProductId;
	private String childProductNo;
	private String childVersionNo;
	private String childProductName;
	
	private float childCount;
	
	private Date parentLatestModifyDate;
	
	public BomInfo(int parentProductId, int childProductId, float childCount) {
		this.parentProductId = parentProductId;
		this.childProductId = childProductId;
		this.childCount = childCount;
	}
	
	public int getParentProductId() {
		return parentProductId;
	}
	
	public int getChildProductId() {
		return childProductId;
	}
	
	public float getChildCount() {
		return childCount;
	}
	
	public void setChildCount(float childCount) {
		this.childCount = childCount;
	}
	
	public void setParentProductNo (String parentProductNo) {
		this.parentProductNo = parentProductNo;
	}
	
	public String getParentProductNo() {
		return parentProductNo;
	}
	
	public void setParentVersionNo(String parentVersionNo) {
		this.parentVersionNo = parentVersionNo;
	}
	
	public String getParentVersionNo() {
		return parentVersionNo;
	}
	
	public void setParentProductName(String parentProductName) {
		this.parentProductName = parentProductName;
	}
	
	public String getParentProductName() {
		return parentProductName;
	}
	
	public void setChildProductNo(String childProductNo) {
		this.childProductNo = childProductNo;
	}
	
	public String getChildProductNo() {
		return childProductNo;
	}
	
	public void setChildVersionNo(String childVersionNo) {
		this.childVersionNo = childVersionNo;
	}
	
	public String getChildVersionNo() {
		return childVersionNo;
	}
	
	public void setChildProductName(String childProductName) {
		this.childProductName = childProductName;
	}
	
	public String getChildProductName() {
		return childProductName;
	}
	
	public void setParentLatestModifyDate(Date parentLatestModifyDate) {
		this.parentLatestModifyDate = parentLatestModifyDate;
	}
	
	public Date getParentLatestModifyDate() {
		return parentLatestModifyDate;
	}
	
	public int compareTo(BomInfo binfo) {
		int b1 = this.getParentProductNo().compareTo(binfo.getParentProductNo());
		if (b1 != 0) {
			return b1;
		} else {
			int b2 = this.getParentVersionNo().compareTo(binfo.getParentVersionNo());
			if (b2 != 0) {
				return b2;
			} else {
				int b3 = this.getParentProductName().compareTo(binfo.getParentProductName());
				if (b3 != 0) {
					return b3;
				} else {
					int b4 = this.getChildProductNo().compareTo(binfo.getChildProductNo());
					if (b4 != 0) {
						return b4;
					} else {
						int b5 = this.getChildVersionNo().compareTo(binfo.getChildVersionNo());
						if (b5 != 0) {
							return b5;
						} else {
							int b6 = this.getChildProductName().compareTo(binfo.getChildProductName());
							return b6;
						}
					}
				}
			}
		}
	}
}
