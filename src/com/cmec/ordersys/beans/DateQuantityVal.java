package com.cmec.ordersys.beans;

import java.io.*;
import java.sql.Date;

public class DateQuantityVal implements Serializable {
	private Date date;
	private float quantity;
		
	public DateQuantityVal(Date date, float quantity) {
		this.date = date;
		this.quantity = quantity;
	}
	
	public Date getDate() {
		return date;
	}
	
	public void setDate(Date date) {
		this.date = date;
	}

	public float getQuantity() {
		return quantity;
	}
	
	public void setQuantity(float quantity) {
		this.quantity = quantity;
	}
}
