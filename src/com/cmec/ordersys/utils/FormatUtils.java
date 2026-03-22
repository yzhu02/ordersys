/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-14
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.utils;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class FormatUtils {
	private static DateFormat defaultDateFormat = new SimpleDateFormat("yyyy-MM-dd");
	
	public static DateFormat getDefaultDateFormat() {
		return defaultDateFormat;
	}
}
