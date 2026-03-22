/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-12
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class IOUtils {

	public static String readStringContent(InputStream inputStream) throws IOException {
		StringBuffer strBuffer = new StringBuffer();
		BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		char[] buff = new char[4096];
		int num = reader.read(buff);
		while (num != -1) {
			String str = new String(buff, 0, num);
			strBuffer.append(str);
			num = reader.read(buff);
		}
		return strBuffer.toString();
	}

}
