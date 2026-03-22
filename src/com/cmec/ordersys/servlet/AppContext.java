/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-12
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class AppContext {
	private static AppContext instance = new AppContext();
	
	private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	
	private AppContext() {
	}
	
	public static AppContext getInstance() {
		return instance;
	}
	
	public static DateFormat getDateFormat() {
		return instance.dateFormat;
	}
}
