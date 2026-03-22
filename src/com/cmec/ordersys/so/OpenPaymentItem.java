package com.cmec.ordersys.so;

import java.io.Serializable;

public class OpenPaymentItem extends BaseDeliveryRecordItem implements Serializable {
	private float remnantQuantity;
	private double remnantAmount;
	
	public float getRemnantQuantity() {
		return remnantQuantity;
	}
	
	public void setRemnantQuantity(float remnantQuantity) {
		this.remnantQuantity = remnantQuantity;
	}
	
	public double getRemnantAmount() {
		return remnantAmount;
	}
	
	public void setRemnantAmount(double remnantAmount) {
		this.remnantAmount = remnantAmount;
	}
}
