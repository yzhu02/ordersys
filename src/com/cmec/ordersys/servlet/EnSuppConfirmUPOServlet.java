package com.cmec.ordersys.servlet;

public class EnSuppConfirmUPOServlet extends SuppConfirmUPOServlet {
	
	protected String getForwardTarget() {
		return "/en_supp_confirm_upo.jsp";
	}
}