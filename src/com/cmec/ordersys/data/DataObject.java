package com.cmec.ordersys.data;

import java.io.*;

public class DataObject implements Serializable {
	private int id;
	
	public DataObject(int id) {
		this.id = id;
	}
	
	public int getId() {
		return id;
	}
}
