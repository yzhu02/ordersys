/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-12
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;

import com.cmec.ordersys.Debugger;
import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.mail.JavaMailSender;
import com.cmec.ordersys.template.MailTemplate;
import com.cmec.ordersys.utils.IOUtils;
import com.cmec.ordersys.utils.OrdersysQry;
import com.cmec.ordersys.utils.StrUtils;

public class UPOPromiseApplyChangeServlet extends AbstractConnHttpServlet {
	static final String $_UID					= "${UID}";
	
	static final String $_USER_NAME				= "${USER_NAME}";
	
	static final String $_SUPPLIER_NO			= "${SUPPLIER_NO}";
	static final String $_SUPPLIER_NAME			= "${SUPPLIER_NAME}";
	
	static final String $_PURCHASE_ORDER_NO		= "${PURCHASE_ORDER_NO}";
	static final String $_DETAIL_ID				= "${DETAIL_ID}";
	
	static final String $_ORDER_DATE			= "${ORDER_DATE}";
	static final String $_PRODUCT_NO			= "${PRODUCT_NO}";
	static final String $_VERSION_NO			= "${VERSION_NO}";
	static final String $_RESIDUAL_QUANTITY		= "${RESIDUAL_QUANTITY}";
	static final String $_DELIVERY_DATE			= "${DELIVERY_DATE}";
	static final String $_SUPP_PROMISE_DATE		= "${SUPP_PROMISE_DATE}";
	static final String $_SUPP_CHANGE_REMARK	= "${SUPP_CHANGE_REMARK}";
	
	static final String $_REQUEST_CONTEXT_URL	= "${REQUEST_CONTEXT_URL}";
	
	DateFormat sdf = AppContext.getDateFormat();
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		String purchaseOrderNo = request.getParameter("purchaseOrderNo");
		String userName = null;
		
		try {
			userName = OrdersysQry.getPoUserName(purchaseOrderNo);
		} catch (SQLException e) {
			getLogger().error(e);
			response.sendRedirect("/ordersys/exception.html");
			return;
		}
		
		long uid = getNewUID("po_supp_apply_change", "uid");
		
		try {
			savePendingApplyChange(request, uid);
		} catch (SQLException e) {
			getLogger().error(e);
			response.sendRedirect("/ordersys/exception.html");
			return;
		}
		
		String mailContent = null;
		
		InputStream inputStream = null;
		try {
			inputStream = MailTemplate.class.getResourceAsStream(MailTemplate.UPO_PROMISE_APPLY_CHANGE_TEMPLATE_FILE);
			mailContent = IOUtils.readStringContent(inputStream);
		} finally {
			if (inputStream != null) {
				inputStream.close();
			}
		}
		
		if (StringUtils.isEmpty(mailContent)) {
			getLogger().warn("Supplier: " + suppInfo.getSupplierName() + 
					" apply change promise date" +
					" but mail content is empty.");
			return;
		}
		
		mailContent = StringUtils.replace(mailContent, $_UID, String.valueOf(uid));
		mailContent = StringUtils.replace(mailContent, $_USER_NAME, userName);
		mailContent = replaceVariables(mailContent, request);
		
		String subject = "供应商:" + suppInfo.getSupplierName() + "请求修改承诺完成日期";
		
		try {
			sendMailToPoUser(userName, subject, mailContent, "text/html;charset=gb2312");
		} catch (SQLException e) {
			getLogger().error(e);
			response.sendRedirect("/ordersys/exception.html");
			return;
		}
		
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(getForwardTarget());
		dispatcher.forward(request, response);
	}

	protected String getForwardTarget() {
		return "/supp_confirm_upo.jsp";
	}
	
	private void savePendingApplyChange(HttpServletRequest request, long uid) throws SQLException {
		String purchaseOrderNo = request.getParameter("purchaseOrderNo");
		String orderDate = request.getParameter("orderDate");
		String detailId = request.getParameter("detailId");
		String productNo = request.getParameter("productNo");
		String versionNo = request.getParameter("versionNo");
		String residualQuantity = request.getParameter("residualQuantity");
		String deliveryDate = request.getParameter("deliveryDate");
		String suppPromiseDate = request.getParameter("suppForecastDate");
		String suppChangeRemark = request.getParameter("suppForecastRemark");
		suppChangeRemark = StrUtils.adaptCharset(suppChangeRemark);
		
		String insSql = "INSERT INTO po_supp_apply_change(" +
				"uid," +
				"purchase_order_no," +
				"order_date," +
				"detail_id," +
				"product_no," +
				"version_no," +
				"residual_quantity," +
				"delivery_date," +
				"supp_forecast_date," +
				"supp_forecast_remark) " +
				"VALUES(?,?,?,?,?,?,?,?,?,?) ";
		
		Object[] paramValues;
		try {
			paramValues = new Object[] {
					uid,
					purchaseOrderNo,
					new java.sql.Date(sdf.parse(orderDate).getTime()),
					Long.valueOf(detailId),
					productNo,
					versionNo,
					Double.valueOf(residualQuantity),
					new java.sql.Date(sdf.parse(deliveryDate).getTime()),
					new java.sql.Date(sdf.parse(suppPromiseDate).getTime()),
					suppChangeRemark
			};
			
			JdbcTemplate.doUpdate(insSql, paramValues);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private long getNewUID(String tableName, String idField) {
		
		String sql = "SELECT isnull(max(" + idField + "), 0) AS max_val FROM " + tableName;
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				long newUID = 0;
				if (rs.next()) {
					newUID = rs.getLong("max_val");
					++newUID;
				}
				return Long.valueOf(newUID);
			}
		};
		
		return (Long) JdbcTemplate.doQueryCallback(callback, sql);
	}
	
	private String replaceVariables(String mailContent, HttpServletRequest request) {
		String suppPromiseDate = request.getParameter("suppForecastDate");
		String suppChangeRemark = request.getParameter("suppForecastRemark");
		suppChangeRemark = StrUtils.adaptCharset(suppChangeRemark);
		
		String purchaseOrderNo = request.getParameter("purchaseOrderNo");
		String detailId = request.getParameter("detailId");
		
		String orderDate = request.getParameter("orderDate");
		String productNo = request.getParameter("productNo");
		String versionNo = request.getParameter("versionNo");
		String residualQuantity = request.getParameter("residualQuantity");
		String deliveryDate = request.getParameter("deliveryDate");
		
		SupplierInfo suppInfo = (SupplierInfo) request.getSession().getAttribute("supplierInfo");
		
		mailContent = StringUtils.replace(mailContent, $_SUPPLIER_NO, suppInfo.getSupplierNo());
		mailContent = StringUtils.replace(mailContent, $_SUPPLIER_NAME, suppInfo.getSupplierName());
		
		mailContent = StringUtils.replace(mailContent, $_PURCHASE_ORDER_NO, purchaseOrderNo);
		mailContent = StringUtils.replace(mailContent, $_DETAIL_ID, detailId);
		
		mailContent = StringUtils.replace(mailContent, $_ORDER_DATE, orderDate);
		mailContent = StringUtils.replace(mailContent, $_PRODUCT_NO, productNo);
		mailContent = StringUtils.replace(mailContent, $_VERSION_NO, versionNo);
		mailContent = StringUtils.replace(mailContent, $_RESIDUAL_QUANTITY, residualQuantity);
		mailContent = StringUtils.replace(mailContent, $_DELIVERY_DATE, deliveryDate);
		mailContent = StringUtils.replace(mailContent, $_SUPP_PROMISE_DATE, suppPromiseDate);
		mailContent = StringUtils.replace(mailContent, $_SUPP_CHANGE_REMARK, suppChangeRemark);
		
		StringBuffer requestUrl = request.getRequestURL();
		String requestContextUrl = StrUtils.parseParentPath(requestUrl.toString());
		mailContent = StringUtils.replace(mailContent, $_REQUEST_CONTEXT_URL, requestContextUrl);
		
		return mailContent;
	}
	
	private void sendMailToPoUser(String poUserName, String subject, String mailContent, String contentType)
	throws SQLException {
		String to = OrdersysQry.getUserEmailAddr(poUserName);
		JavaMailSender.getSystemMailSender().sendMail(mailContent, contentType, subject, new String[] {to}, null);
		if (Debugger.isDebug()) {
			System.out.println("Mail Content: " + mailContent);
			System.out.println("Send mail to PO user: " + to + " OK.");
		}
	}
}