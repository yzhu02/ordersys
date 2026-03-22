/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-20
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys;

public class Debugger {
	private static Debugger instance = new Debugger();
	
	private boolean DEBUG = false;
	
	private Debugger() {
	}
	
	public static boolean isDebug() {
		return instance.DEBUG;
	}
}
