/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-21
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.po;

import java.lang.reflect.Method;
import java.util.Comparator;

import org.apache.commons.lang.StringUtils;

public class PODComparator implements Comparator<PurchaseOrderDetail> {

	public static final String ORDER_TYPE_ASC	= "ASC";
	public static final String ORDER_TYPE_DESC	= "DESC";
	
	private String orderBy;
	private String orderType;
	
	public PODComparator(String orderBy, String orderType) {
		this.orderBy = orderBy;
		this.orderType = orderType;
	}
	
	public int compare(PurchaseOrderDetail o1, PurchaseOrderDetail o2) {
		try {
			int result = 0;
			Method m = PurchaseOrderDetail.class.getMethod(getGetter(orderBy));
			Comparable v1 = (Comparable) m.invoke(o1, null);
			Comparable v2 = (Comparable) m.invoke(o2, null);
			if (v1 == null) {
				result = (v2 == null ? 0 : -1);
			} else if (v2 == null) {
				result = (v1 == null ? 0 : 1);
			} else {
				result = v1.compareTo(v2);
			}
			if (ORDER_TYPE_DESC.equalsIgnoreCase(orderType)) {
				return -result;
			} else {
				return result;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	String getGetter(String getterName) {
		return "get" + StringUtils.capitalize(getterName);
	}
}
