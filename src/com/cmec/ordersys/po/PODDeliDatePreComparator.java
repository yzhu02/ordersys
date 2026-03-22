package com.cmec.ordersys.po;

import java.util.*;

public class PODDeliDatePreComparator implements Comparator<PurchaseOrderDetail> {
	public int compare(PurchaseOrderDetail p1, PurchaseOrderDetail p2) {
		int result = p1.getDeliveryDate().compareTo(p2.getDeliveryDate());
		if (result != 0) {
			return result;
		} else {
			result = p1.getOrderDate().compareTo(p2.getOrderDate());
			if (result != 0) {
				return result;
			} else {
				result = p1.getPurchaseOrderNo().compareTo(p2.getPurchaseOrderNo());
				if (result != 0) {
					return result;
				} else {
					result = p1.getProductNo().compareTo(p2.getProductNo());
					if (result != 0) {
						return result;
					} else {
						return p1.getVersionNo().compareTo(p2.getVersionNo());
					}
				}
			}
		}
	}
	
	public boolean equals(Object obj) {
		return obj instanceof PODDeliDatePreComparator;
	}
}