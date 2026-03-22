/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-4
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.po.PurchaseOrderDetail;

public class UPODetailQryServlet extends AbstractConnHttpServlet {
	
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		PurchaseOrderDetail pod = null;
		String paramInx = request.getParameter("inx");
		if (paramInx != null) {
			int inx = Integer.parseInt(request.getParameter("inx"));
			List<PurchaseOrderDetail> upoList = (List<PurchaseOrderDetail>) session.getAttribute("unfinishedPurchaseOrders");
			pod = upoList.get(inx);
		} else {
			//TODO implement here to support request this servlet directly.
		}
		
		request.setAttribute("upoDetail", refreshPOD(pod));
		
		List<PurchaseOrderDetail> upoHistoryList = getPODIntersuppHistoryList(pod);
		request.setAttribute("upoHistoryList", upoHistoryList);
		
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(getForwardTarget());
		dispatcher.forward(request, response);
	}

	protected String getForwardTarget() {
		return "/supp_confirm_upo_detail.jsp";
	}
	
	private PurchaseOrderDetail refreshPOD(final PurchaseOrderDetail pod) {
		StringBuffer strBuf = new StringBuffer()
		.append("SELECT * FROM purchase_order_detail ")
		.append("WHERE order_no='").append(pod.getPurchaseOrderNo()).append("' ")
		.append("AND detail_id=").append(pod.getDetailId());
		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				if (rs.next()) {
					pod.setSuppForecastDate(rs.getDate("supp_forecast_date"));
					pod.setSuppConfirmDate(rs.getDate("supp_confirm_date"));
					pod.setSuppForecastRemark(rs.getString("supp_forecast_remark"));
					pod.setForecastFeedbackRemark(rs.getString("forecast_feedback_remark"));
					pod.setStatus(rs.getInt("status"));
				}
				return pod;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);

		return pod;
	}
	
	private List<PurchaseOrderDetail> getPODIntersuppHistoryList(PurchaseOrderDetail pod) {
		final List<PurchaseOrderDetail> upoHistoryList = new ArrayList<PurchaseOrderDetail>();
		
		StringBuffer strBuf = new StringBuffer()
		.append("SELECT * FROM po_detail_intersupp_history ")
		.append("WHERE order_no='").append(pod.getPurchaseOrderNo()).append("' ")
		.append("AND detail_id=").append(pod.getDetailId());
		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					PurchaseOrderDetail item = new PurchaseOrderDetail();
					item.setPurchaseOrderNo(rs.getString("order_no"));
					item.setDetailId(rs.getInt("detail_id"));
					item.setProductId(rs.getInt("product_id"));
					item.setProductNo(rs.getString("product_no"));
					item.setVersionNo(rs.getString("version_no"));
					item.setPrice(rs.getDouble("price"));
					item.setReqQuantity(rs.getFloat("quantity"));
					item.setResidualQuantity(rs.getFloat("quantity"));
					item.setDeliveryDate(rs.getDate("delivery_date"));
					item.setSuppForecastDate(rs.getDate("supp_forecast_date"));
					item.setSuppConfirmDate(rs.getDate("supp_confirm_date"));
					item.setSuppForecastRemark(rs.getString("supp_forecast_remark"));
					item.setForecastFeedbackRemark(rs.getString("forecast_feedback_remark"));
					item.setStatus(rs.getInt("status"));
					upoHistoryList.add(item);
				}
				return upoHistoryList;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);
		
		return upoHistoryList;
	}
}
