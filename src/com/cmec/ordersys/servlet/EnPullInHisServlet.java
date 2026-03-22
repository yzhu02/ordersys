package com.cmec.ordersys.servlet;


public class EnPullInHisServlet extends PullInHisServlet {

	protected String getForwardTarget() {
		return "/en_pullin_his_result.jsp";
	}
}
