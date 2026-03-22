package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.po.PurchaseOrderDetail;

public class SuppConfirmUPOServlet extends AbstractConnHttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		String strQuery
			= "UPDATE purchase_order_detail SET "
			+ "supp_forecast_date=?, "
			+ "supp_confirm_date=? "
			+ "WHERE detail_id=? ";
		
		java.sql.Date currDate = new java.sql.Date(Calendar.getInstance().getTimeInMillis());
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		List<PODTemp> podTempList = new ArrayList<PODTemp>();
		Enumeration<String> paraNames = request.getParameterNames();
		while (paraNames.hasMoreElements()) {
			try {
				String paraName = paraNames.nextElement();
				String paraValue = request.getParameter(paraName);
				if (!"confirm_submit".equals(paraName) && paraValue != null && !"".equals(paraValue)) {
					Integer detailId = Integer.valueOf(paraName);
					java.sql.Date suppForecastDate = 
						new java.sql.Date(sdf.parse(paraValue).getTime());
					
					Object[] paramValues = new Object[] {
							suppForecastDate,
							currDate,
							detailId
					};
					JdbcTemplate.doUpdate(strQuery, paramValues);
					
					podTempList.add(new PODTemp(detailId, suppForecastDate, currDate));
				}
			} catch (Exception e) {
				getLogger().error(e);
			}
		}
		
		List<PurchaseOrderDetail> unfinishedPurchaseOrders = (List<PurchaseOrderDetail>) session.getAttribute("unfinishedPurchaseOrders");
		updatePODList(unfinishedPurchaseOrders, podTempList);
		
		startUpdateSoReadyDate(podTempList);
		
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(getForwardTarget());
		dispatcher.forward(request, response);
	}
	
	protected String getForwardTarget() {
		return "/supp_confirm_upo.jsp";
	}
	
	void updatePODList(List<PurchaseOrderDetail> podList, List<PODTemp> podTempList) {
		Collections.sort(podTempList);
		List<Integer> tempIdList = new ArrayList<Integer>();
		for (int i=0; i<podTempList.size(); i++) {
			tempIdList.add(podTempList.get(i).getDetailId());
		}
		
		for (PurchaseOrderDetail pod : podList) {
			int detailId = pod.getDetailId();
			int inx = Collections.binarySearch(tempIdList, detailId);
			if (inx >= 0) {
				PODTemp podTemp = podTempList.get(inx);
				pod.setSuppForecastDate(podTemp.getSuppForecastDate());
				pod.setSuppConfirmDate(podTemp.getSuppConfirmDate());
			}
		}
	}
	
	void startUpdateSoReadyDate(List<PODTemp> podTempList) {
		UpdateSoReadyDateJob job = new UpdateSoReadyDateJob(podTempList);
		Thread t = new Thread(job);
		t.start();
	}
	
	static String constructSQLToUpdateSoReadyDate() {
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("")
		.append("DECLARE @po_detail_id INT ")
		.append("DECLARE @po_forecast_date DATETIME ")
		.append("SELECT @po_detail_id=?, @po_forecast_date=? ")
		.append(" ")
		.append("DECLARE @po_no CHAR(16) ")
		.append("DECLARE @po_p_id INT ")
		.append("DECLARE @so_no CHAR(16) ")
		.append(" ")
		.append("SELECT @po_no=pd.order_no, @po_p_id=pd.product_id, @so_no=po.export_order_no ")
		.append("FROM purchase_order_detail AS pd ")
		.append("JOIN purchase_orders AS po ON po.order_no=pd.order_no ")
		.append("WHERE detail_id=@po_detail_id ")
		.append(" ")
		.append("SELECT * INTO #1 ")
		.append("	FROM ( ")
		.append("	SELECT detail_id AS so_detail_id, @po_forecast_date AS ready_date ")
		.append("	FROM export_order_detail ")
		.append("	WHERE order_no=@so_no AND product_id=@po_p_id ")
		.append("	UNION ")
		.append("	SELECT sd.detail_id AS so_detail_id, @po_forecast_date AS ready_date ")
		.append("	FROM export_order_detail AS sd ")
		.append("	JOIN bom AS b ON b.sub_product_id=sd.product_id ")
		.append("	WHERE sd.order_no=@so_no AND b.product_id=@po_p_id ")
		.append(") AS a ")
		.append(" ")
		.append("SELECT ")
		.append("	t1.so_detail_id, ")
		.append("	CASE WHEN t1.ready_date<a.ready_date THEN a.ready_date ELSE t1.ready_date END AS ready_date, ")
		.append("	a.remark ")
		.append("INTO #2 ")
		.append("FROM #1 AS t1 ")
		.append("JOIN export_order_ready_date AS a ON a.detail_id=t1.so_detail_id ")
		.append(" ")
		.append("INSERT INTO #2(so_detail_id, ready_date) ")
		.append("SELECT so_detail_id, ready_date FROM #1 ")
		.append("WHERE NOT EXISTS (SELECT a.detail_id FROM export_order_ready_date AS a JOIN #2 AS t2 ON t2.so_detail_id=a.detail_id) ")
		.append(" ")
		.append("DELETE FROM export_order_ready_date ")
		.append("FROM export_order_ready_date AS a JOIN #2 AS t2 ON t2.so_detail_id=a.detail_id ")
		.append(" ")
		.append("INSERT INTO export_order_ready_date ")
		.append("SELECT * FROM #2 ")
		.append(" ")
		.append("DROP TABLE #1 ")
		.append("DROP TABLE #2 ");
		return strBuf.toString();
	}
	
	private class UpdateSoReadyDateJob implements Runnable {
		List<PODTemp> podTempList;
		
		private String strSql;
	
		UpdateSoReadyDateJob(List<PODTemp> podTempList) {
			this.podTempList = podTempList;
			strSql = constructSQLToUpdateSoReadyDate();
		}
	
		public void run() {
			for (PODTemp podTemp : podTempList) {
				Object[] paramValues = new Object[] {
						podTemp.getDetailId(),
						podTemp.getSuppForecastDate()
				};
				JdbcTemplate.doUpdate(strSql, paramValues);
			}
		}
	}
}

class PODTemp implements Comparable<PODTemp> {
	int detailId;
	java.sql.Date suppForecastDate;
	java.sql.Date suppConfirmDate;
	
	PODTemp(int detailId, java.sql.Date suppForecastDate, java.sql.Date suppConfirmDate) {
		this.detailId = detailId;
		this.suppForecastDate = suppForecastDate;
		this.suppConfirmDate = suppConfirmDate;
	}
	
	int getDetailId() {
		return detailId;
	}
	
	java.sql.Date getSuppForecastDate() {
		return suppForecastDate;
	}
	
	java.sql.Date getSuppConfirmDate() {
		return suppConfirmDate;
	}
	
	public boolean equals(Object obj) {
		if (!(obj instanceof PODTemp)) return false;
		return Integer.valueOf(getDetailId()).equals(((PODTemp) obj).getDetailId());
	}
	
	public int compareTo(PODTemp another) {
		if (another == null) return 1;
		return Integer.valueOf(getDetailId()).compareTo(another.getDetailId());
	}
}