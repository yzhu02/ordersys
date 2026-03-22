/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-20
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cmec.ordersys.po.POShareQry;
import com.cmec.ordersys.po.SuppApplyChangeInfo;

public class OpSuppApplyChangeServlet extends AbstractConnHttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		String uid = request.getParameter("uid");
		SuppApplyChangeInfo suppApplyChangeInfo = POShareQry.getSuppApplyChangeInfo(Long.valueOf(uid));
		request.getSession().setAttribute("suppApplyChangeInfo", suppApplyChangeInfo);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(getForwardTarget());
		dispatcher.forward(request, response);
	}

	protected String getForwardTarget() {
		return "/op_supp_apply_change.jsp";
	}
}
