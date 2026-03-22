/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-13
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

public class EnUPODetailConfirmServlet extends UPODetailConfirmServlet {
	protected String getForwardTarget() {
		return "/en_supp_confirm_upo.jsp";
	}
}
