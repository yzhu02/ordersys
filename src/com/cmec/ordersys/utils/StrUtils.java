/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-13
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.utils;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class StrUtils {
	public static String adaptCharset(String str) {
		try {
			return new String(str.getBytes("ISO8859-1"));
		} catch (UnsupportedEncodingException e) {
			return str;
		}
	}
	
	public static List<String> toList(String str, String delim) {
		if (str == null) {
			return null;
		}
		List<String> strList = new ArrayList<String>();
		StringTokenizer stk = new StringTokenizer(str, delim);
		while (stk.hasMoreTokens()) {
			strList.add(stk.nextToken());
		}
		return strList;
	}
	
	public static String parseParentPath(String path) {
		if (path.endsWith("/")) {
			if (path.length() == 1) {
				return "";
			} else {
				path = path.substring(0, path.length() - 1);
			}
		}
		int inx = path.lastIndexOf('/');
		if (inx != -1) {
			path = path.substring(0, inx);
		}
		return path;
	}
	
	public static String parseEmailAccount(String emailUrl) {
		int inx = emailUrl.indexOf("@");
		if (inx != -1) {
			return emailUrl.substring(0, inx);
		}
		return emailUrl;
	}
}
