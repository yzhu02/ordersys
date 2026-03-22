/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-18
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.utils;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import com.cmec.ordersys.Debugger;
import com.cmec.ordersys.po.SuppApplyChangeInfo;

public class MiscUtils {
	public static String replaceByReqParam(String content, HttpServletRequest request) {
		Enumeration enu = request.getParameterNames();
		while (enu.hasMoreElements()) {
			String paraName = (String) enu.nextElement();
			String paraValue = request.getParameter(paraName);
			paraValue = StrUtils.adaptCharset(paraValue);
			String varName = "${" + paraName + "}";
			if (Debugger.isDebug()) {
				System.out.println("paraName: " + paraName);
				System.out.println("paraValue: " + paraValue);
				System.out.println("varName: " + varName);
			}
			content = StringUtils.replace(content, varName, paraValue);
		}
		return content;
	}

	public static String replaceByReflect(String replySupplierContent, SuppApplyChangeInfo acInfo) {
		Method[] methods = acInfo.getClass().getMethods();
		for (Method m : methods) {
			String propName = m.getName();
			if (propName.startsWith("get") || propName.startsWith("is")) {
				if (propName.startsWith("get")) {
					propName = propName.substring(3);
				} else if (propName.startsWith("is")) {
					propName = propName.substring(2);
				}
				
				String paraValue = null;
				try {
					paraValue = String.valueOf(m.invoke(acInfo, (Object[]) null));
				} catch (Exception e) {
					e.printStackTrace();
					break;
				}

				List<Integer> inxList = new ArrayList<Integer>(3);
				for (int i=0; i<propName.length(); i++) {
					if (i > 0 && i < propName.length() - 1) {
						if (Character.isUpperCase(propName.charAt(i))) {
							inxList.add(Integer.valueOf(i));
						}
					}
				}
				String paraName = propName.toUpperCase();
				if (inxList.size() > 0) {
					StringBuffer strBuff = new StringBuffer().append(propName.substring(0, inxList.get(0)));
					for (int i=0; i<inxList.size(); i++) {
						strBuff.append("_");
						if (i != 0) {
							strBuff.append(propName.substring(inxList.get(i-1), inxList.get(i)));
						}
					}
					paraName = strBuff.toString().toUpperCase();
				}
				paraName = "${" + paraName + "}";
				if (Debugger.isDebug()) {
					System.out.println("reflect para name: " + paraName);
				}
				replySupplierContent = StringUtils.replace(replySupplierContent, paraName, paraValue);
			}
		}
		
		return replySupplierContent;
	}
}
