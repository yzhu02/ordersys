package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.cmec.ordersys.beans.BomInfo;
import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;

public class SuppBOMServlet extends AbstractConnHttpServlet {
	private String supplierNo = null;
	
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		this.supplierNo = suppInfo.getSupplierNo();
		List<BomInfo> supplierBOM = getSupplierBOMList();
		session.setAttribute("supplierBOM", supplierBOM);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/supp_bom.jsp");
		dispatcher.forward(request, response);
	}

	
	List<BomInfo> getSupplierBOMList() {
		final List<BomInfo> list = new ArrayList<BomInfo>();
		
		String strQuery =
			"SELECT "
			+ "	a.pa_product_id, "
			+ "	pa.product_no AS pa_product_no, "
			+ "	pa.version_no AS pa_version_no, "
			+ "	pa.product_name AS pa_product_name, "
			+ "	pchild.product_id AS child_product_id, "
			+ "	pchild.product_no AS child_product_no, "
			+ "	pchild.version_no AS child_version_no, "
			+ "	pchild.product_name AS child_product_name, "
			+ "	b.sub_product_quantity AS child_count, "
			+ "	pa.latest_modify_date AS pa_latest_modify_date "
			+ "FROM ( "
			+ "	SELECT b.product_id AS pa_product_id "
			+ "	FROM product_detail AS de "
			+ "	JOIN bom AS b ON b.sub_product_id=de.product_id "
			+ "	WHERE de.supplier_no='" + this.supplierNo + "' "
			+ ") AS a "
			+ "JOIN products AS pa ON pa.product_id=a.pa_product_id "
			+ "JOIN bom AS b ON b.product_id=a.pa_product_id "
			+ "JOIN products AS pchild ON pchild.product_id=b.sub_product_id ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					int parentProductId = rs.getInt("pa_product_id");
					int childProductId = rs.getInt("child_product_id");
					float childCount = rs.getFloat("child_count");
					BomInfo bomInfo = new BomInfo(parentProductId, childProductId, childCount);
					bomInfo.setParentProductNo(rs.getString("pa_product_no"));
					bomInfo.setParentVersionNo(rs.getString("pa_version_no"));
					bomInfo.setParentProductName(rs.getString("pa_product_name"));
					bomInfo.setChildProductNo(rs.getString("child_product_no"));
					bomInfo.setChildVersionNo(rs.getString("child_version_no"));
					bomInfo.setChildProductName(rs.getString("child_product_name"));
					bomInfo.setParentLatestModifyDate(rs.getDate("pa_latest_modify_date"));
					list.add(bomInfo);
				}
				return list;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);
		
		Collections.sort(list);
		
		return list;
	}
}
