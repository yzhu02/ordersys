/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-7
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.po.PurchaseOrderDetail;
import com.cmec.ordersys.utils.StrUtils;

public class UPODetailConfirmServlet extends AbstractConnHttpServlet {
	DateFormat sdf = AppContext.getDateFormat();
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		String paramDetailId = request.getParameter("detailId");
		String paramSuppForecastDate = request.getParameter("suppForecastDate");
		String paramSuppForecastRemark = request.getParameter("suppForecastRemark");
		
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
			if (StringUtils.isEmpty(paramSuppForecastDate)) {
				modify(detailId, suppForecastRemark, currDate);
			} else {
				suppForecastDate = new java.sql.Date(sdf.parse(paramSuppForecastDate).getTime());
				modify(detailId, suppForecastDate, suppForecastRemark, currDate);
			}
		} catch (Exception e) {
			getLogger().error(e);
			response.sendRedirect("/ordersys/exception.html");
			return;
		}
		
		List<PurchaseOrderDetail> unfinishedPurchaseOrders = (List<PurchaseOrderDetail>) session.getAttribute("unfinishedPurchaseOrders");
		updatePODList(unfinishedPurchaseOrders, detailId, suppForecastDate, currDate, suppForecastRemark);
		
		startUpdateSoReadyDate(detailId, suppForecastDate);
		
		String forwardTarget = getForwardTarget();
		if (forwardTarget != null) {
			RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(forwardTarget);
			dispatcher.forward(request, response);
		}
	}
	
	void modify(int detailId,
			java.sql.Date suppForecastDate,
			String suppForecastRemark,
			java.sql.Date currDate)
	throws Exception {
		
		String strQuery
		= "UPDATE purchase_order_detail SET "
			+ "supp_forecast_date=?, "
			+ "supp_confirm_date=?, "
			+ "supp_forecast_remark=? "
			+ "WHERE detail_id=? ";
		
		Object[] paramValues = new Object[] {
				suppForecastDate,
				currDate,
				suppForecastRemark,
				Integer.valueOf(detailId)
		};
		
		JdbcTemplate.doUpdate(strQuery, paramValues);
	}
	
	void modify(int detailId,
			String suppForecastRemark,
			java.sql.Date currDate)
	throws Exception {
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("UPDATE purchase_order_detail SET ")
		.append("supp_confirm_date='").append(sdf.format(currDate)).append("', ")
		.append("supp_forecast_remark='").append(suppForecastRemark).append("' ")
		.append("WHERE detail_id=").append(String.valueOf(detailId));
		
		JdbcTemplate.doUpdate(strBuf.toString(), null);
	}
	
	protected String getForwardTarget() {
		return "/supp_confirm_upo.jsp";
	}
	
	void updatePODList(List<PurchaseOrderDetail> podList,
			int detailId, 
			java.sql.Date suppForecastDate,
			java.sql.Date currDate,
			String suppForecastRemark) {
		
		for (PurchaseOrderDetail pod : podList) {
			if (pod.getDetailId() == detailId) {
				pod.setSuppForecastDate(suppForecastDate);
				pod.setSuppConfirmDate(currDate);
				pod.setSuppForecastRemark(suppForecastRemark);
				break;
			}
		}
	}
	
	void startUpdateSoReadyDate(int detailId, java.sql.Date suppForecastDate) {
		UpdateSoReadyDateJob job = new UpdateSoReadyDateJob(detailId, suppForecastDate);
		Thread t = new Thread(job);
		t.start();
	}
}

class UpdateSoReadyDateJob implements Runnable {
	private int detailId;
	private java.sql.Date suppForecastDate;
	
	private String strSql;
	
	static final Log logger = LogFactory.getLog(UpdateSoReadyDateJob.class);
	
	UpdateSoReadyDateJob(int detailId, java.sql.Date suppForecastDate) {
		this.detailId = detailId;
		this.suppForecastDate = suppForecastDate;
		
		this.strSql = SuppConfirmUPOServlet.constructSQLToUpdateSoReadyDate();
	}

	public void run() {
		Object[] paramValues = new Object[] {
				Integer.valueOf(detailId),
				suppForecastDate
		};
		
		JdbcTemplate.doUpdate(strSql, paramValues);
	}
}