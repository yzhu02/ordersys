package com.cmec.ordersys.servlet;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.lang.StringUtils;

import com.cmec.ordersys.beans.*;
import com.cmec.ordersys.po.*;

public class UnfinishedPurchaseOrdersServlet extends AbstractConnHttpServlet {
	
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		List<PurchaseOrderDetail> unfinishedPurchaseOrders 
			= POCommon.getUnfinishedPurchaseOrderDetailList(suppInfo.getSupplierNo());
		session.setAttribute("unfinishedPurchaseOrders", unfinishedPurchaseOrders);
		RequestDispatcher dispatcher = null;
		String reqConfirm = request.getParameter("req_confirm");
		if (reqConfirm != null && "y".equals(reqConfirm)) {
			dispatcher = getServletContext().getRequestDispatcher(getConfirmForwardTarget());
		} else {
			dispatcher = getServletContext().getRequestDispatcher(getQueryForwardTarget());
		}
		dispatcher.forward(request, response);
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		List<PurchaseOrderDetail> unfinishedPurchaseOrders = null;
		
		String orderBy = request.getParameter("orderBy");
		String orderType = "";
		if (!StringUtils.isEmpty(orderBy)) {
			unfinishedPurchaseOrders = (List<PurchaseOrderDetail>) session.getAttribute("unfinishedPurchaseOrders");
			if (unfinishedPurchaseOrders == null) {
				unfinishedPurchaseOrders = POCommon.getUnfinishedPurchaseOrderDetailList(suppInfo.getSupplierNo());
				session.setAttribute("unfinishedPurchaseOrders", unfinishedPurchaseOrders);
			}
			orderType = request.getParameter("orderType");
			PODComparator comparator = new PODComparator(orderBy, orderType);
			Collections.sort(unfinishedPurchaseOrders, comparator);
		} else {
			unfinishedPurchaseOrders = POCommon.getUnfinishedPurchaseOrderDetailList(suppInfo.getSupplierNo());
			session.setAttribute("unfinishedPurchaseOrders", unfinishedPurchaseOrders);
		}
		
		request.setAttribute("orderBy", orderBy);
		request.setAttribute("orderType", orderType);
		
		RequestDispatcher dispatcher = null;
		String reqConfirm = request.getParameter("req_confirm");
		if (reqConfirm != null && "y".equals(reqConfirm)) {
			dispatcher = getServletContext().getRequestDispatcher(getConfirmForwardTarget());
		} else {
			dispatcher = getServletContext().getRequestDispatcher(getQueryForwardTarget());
		}
		dispatcher.forward(request, response);
	}
	
	protected String getConfirmForwardTarget() {
		return "/supp_confirm_upo.jsp";
	}
	
	protected String getQueryForwardTarget() {
		return "/unfinished_purchase_orders.jsp";
	}
}
