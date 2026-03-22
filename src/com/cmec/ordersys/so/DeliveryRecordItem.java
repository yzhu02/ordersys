package com.cmec.ordersys.so;

import java.io.*;
import java.sql.*;

public class DeliveryRecordItem extends BaseDeliveryRecordItem implements Serializable {
	private float outQuantity;
	private float moneyAmount;
	
	public float getOutQuantity() {
		return outQuantity;
	}
	
	public void setOutQuantity(float outQuantity) {
		this.outQuantity = outQuantity;
	}
	
	public float getMoneyAmount() {
		return moneyAmount;
	}
	
	public void setMoneyAmount(float moneyAmount) {
		this.moneyAmount = moneyAmount;
	}
}
