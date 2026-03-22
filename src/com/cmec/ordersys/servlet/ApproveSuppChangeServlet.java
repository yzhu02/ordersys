/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-13
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.Calendar;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;

import com.cmec.ordersys.beans.EmailSettingInfo;
import com.cmec.ordersys.mail.JavaMailSender;
import com.cmec.ordersys.po.POShareQry;
import com.cmec.ordersys.po.SuppApplyChangeInfo;
import com.cmec.ordersys.template.MailTemplate;
import com.cmec.ordersys.utils.AccountAuth;
import com.cmec.ordersys.utils.IOUtils;
import com.cmec.ordersys.utils.MiscUtils;
import com.cmec.ordersys.utils.OrdersysQry;
import com.cmec.ordersys.utils.StrUtils;

/**
 * 
 * @author zhuyanfeng
 *
 */
public class ApproveSuppChangeServlet extends UPODetailConfirmServlet {
	public static final String $_RESULT	= MailTemplate.$_RESULT;
	
	public static final String REPLY_SUPPLIER_TEMPLATE_FILE
	= MailTemplate.REPLY_SUPPLIER_TEMPLATE_FILE;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		String poUserName = request.getParameter("USER_NAME");
		String poPassword = request.getParameter("PASSWORD");
		if (!AccountAuth.isValid(poUserName, poPassword)) {
			response.sendRedirect("/ordersys/invalid_user_pwd.jsp");
			return;
		}
		
		doUpdate(request, response);
		
		EmailSettingInfo poUserEmailInfo = OrdersysQry.getUserEmailSettingInfo(poUserName);
		if (poUserEmailInfo == null) {
			getLogger().error("Cannot execute approve because " + poUserName + "'s email is empty.");
			return;
		}
		
		JavaMailSender poUserSender = JavaMailSender.getMailSender(
				poUserEmailInfo.getUserName(),
				poUserEmailInfo.getPassword(),
				poUserEmailInfo.getFrom());
		
		doReplySupplier(request, response, poUserSender);
		
//		doSendMailToSoUser(request, response, poUserSender);
		
		String forwardTarget = getForwardTarget();
		if (forwardTarget != null) {
			RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(forwardTarget);
			dispatcher.forward(request, response);
		}
	}
	
	protected void doUpdate(HttpServletRequest request, HttpServletResponse response) 
	throws ServletException, IOException {
		String paramDetailId = request.getParameter("DETAIL_ID");
		String paramSuppPromiseDate = request.getParameter("SUPP_PROMISE_DATE");
		String paramSuppForecastRemark = request.getParameter("SUPP_CHANGE_REMARK");
		
		java.sql.Date currDate = new java.sql.Date(Calendar.getInstance().getTimeInMillis());
		
		int detailId = -1;
		try {
			detailId = Integer.valueOf(paramDetailId).intValue();
		} catch (Exception e) {
			getLogger().error(e);
			return;
		}
		if (detailId == -1) {
			getLogger().error("cannot execute confirmation: detailId == -1");
			return;
		}
		
		String suppForecastRemark = paramSuppForecastRemark;
		suppForecastRemark = StrUtils.adaptCharset(suppForecastRemark);
		
		java.sql.Date suppForecastDate = null;
		
		try {
			if (StringUtils.isEmpty(paramSuppPromiseDate)) {
				modify(detailId, suppForecastRemark, currDate);
			} else {
				suppForecastDate = new java.sql.Date(sdf.parse(paramSuppPromiseDate).getTime());
				modify(detailId, suppForecastDate, suppForecastRemark, currDate);
			}
		} catch (Exception e) {
			getLogger().error(e);
			response.sendRedirect("/ordersys/exception.html");
			return;
		}
		
		startUpdateSoReadyDate(detailId, suppForecastDate);
	}
	
	protected String getForwardTarget() {
		return "/op_result.jsp";
	}
	
	private void doReplySupplier(HttpServletRequest request, HttpServletResponse response, JavaMailSender sender)
	throws ServletException, IOException {
		InputStream inputStream = null;
		
		String replySupplierContent = null;
		try {
			inputStream = MailTemplate.class.getResourceAsStream(REPLY_SUPPLIER_TEMPLATE_FILE);
			replySupplierContent = IOUtils.readStringContent(inputStream);
		} finally {
			if (inputStream != null) {
				inputStream.close();
			}
		}
		
		String supplierNo = request.getParameter("SUPPLIER_NO");
		if (StringUtils.isEmpty(replySupplierContent)) {
			getLogger().warn("Cannot reply to supplier: " + supplierNo + 
					", because mail content is empty.");
		} else {
			replySupplierContent = MiscUtils.replaceByReqParam(replySupplierContent, request);
			replySupplierContent = replySupplierContent.replace($_RESULT, "通过");
			if (replySupplierContent.indexOf("${") != -1) {
				String uid = request.getParameter("UID");
				if (!StringUtils.isEmpty(uid)) {
					SuppApplyChangeInfo acInfo = POShareQry.getSuppApplyChangeInfo(Long.valueOf(uid));
					if (acInfo != null) {
						replySupplierContent = MiscUtils.replaceByReflect(replySupplierContent, acInfo);
					}
				}
			}
			try {
				String toAddr = OrdersysQry.getSupplierEmailAddr(supplierNo);
				sender.sendMail(replySupplierContent, "text/html;charset=gb2312", "通过修改申请",
						new String[] {toAddr}, null);
			} catch (SQLException e) {
				getLogger().error(e);
			}
		}
	}
	
	private void doSendMailToSoUser(HttpServletRequest request, HttpServletResponse response, JavaMailSender sender)
	throws ServletException, IOException {
		String toSoUserMailContent = null;
		InputStream inputStream = null;
		try {
			inputStream = MailTemplate.class.getResourceAsStream(MailTemplate.SEND_TO_SO_USER_TEMPLATE_FILE);
			toSoUserMailContent = IOUtils.readStringContent(inputStream);
		} finally {
			if (inputStream != null) {
				inputStream.close();
			}
		}
		
		if (StringUtils.isEmpty(toSoUserMailContent)) {
			getLogger().warn("Cannot send mail to sale order user because mail content is empty.");
		} else {
			String purchaseOrderNo = request.getParameter("PURCHASE_ORDER_NO");
			toSoUserMailContent = MiscUtils.replaceByReqParam(toSoUserMailContent, request);
			try {
				String toAddr = OrdersysQry.getSoUserEmailAddrByPoNo(purchaseOrderNo);
				sender.sendMail(toSoUserMailContent, "text/html;charset=gb2312", "采购单交货期修改",
						new String[] {toAddr}, null);
			} catch (SQLException e) {
				getLogger().error(e);
			}
		}
	}
}
