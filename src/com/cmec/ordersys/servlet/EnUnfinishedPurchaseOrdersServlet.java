package com.cmec.ordersys.servlet;

public class EnUnfinishedPurchaseOrdersServlet extends UnfinishedPurchaseOrdersServlet {

	protected String getConfirmForwardTarget() {
		return "/en_supp_confirm_upo.jsp";
	}
	
	protected String getQueryForwardTarget() {
		return "/en_unfinished_purchase_orders.jsp";
	}
}
