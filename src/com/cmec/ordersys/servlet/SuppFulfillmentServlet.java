package com.cmec.ordersys.servlet;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cmec.ordersys.po.*;
import com.cmec.ordersys.beans.*;

public class SuppFulfillmentServlet extends AbstractConnHttpServlet {
	
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		List<SuppFulfillment> suppFulfillmentList = POCommon.getSuppFulfillmentList(suppInfo.getSupplierNo());
		session.setAttribute("suppFulfillments", suppFulfillmentList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/supp_fulfillments.jsp");
		dispatcher.forward(request, response);
	}
}
