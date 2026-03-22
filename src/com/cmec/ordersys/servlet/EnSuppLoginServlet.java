package com.cmec.ordersys.servlet;


public class EnSuppLoginServlet extends SuppLoginServlet {

	protected String getMainForwardTarget() {
		return "/ordersys/en_supp_main.jsp";
	}
	
	protected String getErrorForwardTarget() {
		return "/ordersys/login_error.html";
	}
}
