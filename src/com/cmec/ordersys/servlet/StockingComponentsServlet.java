package com.cmec.ordersys.servlet;

import java.io.*;
import java.util.*;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.cmec.ordersys.beans.CustomerInfo;
import com.cmec.ordersys.common.template.QueryCallback;
import com.cmec.ordersys.common.template.JdbcTemplate;
import com.cmec.ordersys.OrderSysConstants;
import com.cmec.ordersys.so.StockingComponent;

public class StockingComponentsServlet extends AbstractConnHttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		CustomerInfo custInfo = (CustomerInfo) session.getAttribute("customerInfo");
		if (custInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		List<StockingComponent> stockingComponentList = getStockingComponentList(custInfo.getCustomerNo());
		session.setAttribute("stockingComponentList", stockingComponentList);
		RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/stocking_components_result.jsp");
		dispatcher.forward(request, response);
	}
	
	List<StockingComponent> getStockingComponentList(String customerNo) {
		final List<StockingComponent> list = new ArrayList<StockingComponent>();
		
		final Set<Integer> suppliedProductSet = getCustomerSuppliedProducts(customerNo);
		if (suppliedProductSet.isEmpty()) {
			return list;
		}
		
		StringBuffer strBuf = new StringBuffer();
		strBuf.append("SELECT ")
		.append("	p.product_id, ")
		.append("	p.product_no, ")
		.append("	p.version_no, ")
		.append("	p.product_name, ")
		.append("	p.product_en_name, ")
		.append("	ISNULL(i.quantity,0) AS quantity ")
		.append("FROM products AS p ")
		.append("LEFT JOIN ( ")
		.append("	SELECT ")
		.append("		p.product_id, ")
		.append("		SUM(ISNULL(i.quantity,0)) AS quantity ")
		.append("	FROM products AS p ")
		.append("	LEFT JOIN ( ")
		.append("		SELECT ")
		.append("			CASE ")
		.append("				WHEN i.product_id IS NOT NULL THEN i.product_id ")
		.append("				WHEN o.product_id IS NOT NULL THEN o.product_id ")
		.append("				WHEN w.product_id IS NOT NULL THEN w.product_id ")
		.append("			END AS product_id, ")
		.append("			ISNULL(i.entry_quantity,0)-ISNULL(o.out_quantity,0)+ISNULL(w.withdraw_quantity,0) AS quantity ")
		.append("		FROM ( ")
		.append("			SELECT i.product_id,SUM(ISNULL(i.entry_quantity,0)) AS entry_quantity FROM ( ")
		.append("				SELECT product_id,SUM(ISNULL(quantity,0)) AS entry_quantity FROM storehouse_entry WHERE product_id NOT IN (SELECT product_id FROM bom) GROUP BY product_id ")
		.append("				UNION ")
		.append("				SELECT b.sub_product_id,SUM(ISNULL(b.sub_product_quantity,0)*ISNULL(a.quantity,0)) AS entry_quantity FROM storehouse_entry AS a JOIN bom AS b ON a.product_id=b.product_id GROUP BY b.sub_product_id ")
		.append("			) AS i ")
		.append("			GROUP BY i.product_id ")
		.append("		) AS i ")
		.append("		FULL OUTER JOIN ( ")
		.append("			SELECT o.product_id,SUM(ISNULL(o.out_quantity,0)) AS out_quantity FROM ( ")
		.append("				SELECT od.product_id,SUM(ISNULL(od.quantity,0)) AS out_quantity ")
		.append("        FROM out_transport_detail AS od ")
		.append("        JOIN out_transport AS om ON om.out_transport_no=od.out_transport_no ")
		.append("        WHERE (om.disused IS NULL OR om.disused<>1) ")
//		.append("          AND om.status<>").append(OrderSysConstants.OUT_TRANSPORT_STATUS_PREOUT).append(" ")
		.append("          AND om.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ")
		.append("          AND product_id NOT IN (SELECT product_id FROM bom) GROUP BY product_id ")
		.append("				UNION ")
		.append("				SELECT b.sub_product_id,SUM(ISNULL(b.sub_product_quantity,0)*ISNULL(a.quantity,0)) AS sub_out_quantity ")
		.append("        FROM out_transport_detail AS a ")
		.append("        JOIN bom AS b ON a.product_id=b.product_id ")
		.append("        JOIN out_transport AS om ON om.out_transport_no=a.out_transport_no ")
		.append("        WHERE (om.disused IS NULL OR om.disused<>1) ")
//		.append("          AND om.status<>").append(OrderSysConstants.OUT_TRANSPORT_STATUS_PREOUT).append(" ")
		.append("          AND om.status=").append(OrderSysConstants.OUT_TRANSPORT_STATUS_ACKED).append(" ")
		.append("        GROUP BY b.sub_product_id ")
		.append("			) AS o ")
		.append("			GROUP BY o.product_id ")
		.append("		) AS o ON o.product_id=i.product_id ")
		.append("		FULL OUTER JOIN ( ")
		.append("			SELECT w.product_id,SUM(ISNULL(w.withdraw_quantity,0)) AS withdraw_quantity FROM ( ")
		.append("				SELECT product_id,SUM(ISNULL(quantity,0)) AS withdraw_quantity FROM withdraw_goods WHERE status=").append(OrderSysConstants.WITHDRAW_STATUS_NORMAL).append(" AND product_id NOT IN (SELECT product_id FROM bom) GROUP BY product_id ")
		.append("				UNION ")
		.append("				SELECT b.sub_product_id,SUM(ISNULL(b.sub_product_quantity,0)*ISNULL(a.quantity,0)) AS withdraw_quantity FROM withdraw_goods AS a JOIN bom AS b ON a.product_id=b.product_id WHERE status=").append(OrderSysConstants.WITHDRAW_STATUS_NORMAL).append(" GROUP BY b.sub_product_id ")
		.append("			) AS w ")
		.append("			GROUP BY w.product_id ")
		.append("		) AS w ON w.product_id=i.product_id ")
		.append("	) AS i ON p.product_id=i.product_id ")
		.append("	GROUP BY p.product_id ")
		.append(") AS i ON p.product_id=i.product_id ")
		.append("JOIN (SELECT DISTINCT sub_product_id FROM bom) AS bom ON bom.sub_product_id=i.product_id ")
		.append("ORDER BY p.product_no,p.version_no ");
		
		String strQuery = strBuf.toString();
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					Integer productId = Integer.valueOf(rs.getInt("product_id"));
					if (suppliedProductSet.contains(productId)) {
						StockingComponent sc = new StockingComponent();
						sc.setProductNo(rs.getString("product_no"));
						sc.setVersionNo(rs.getString("version_no"));
						sc.setProductNameEn(rs.getString("product_en_name"));
						sc.setQuantity(rs.getDouble("quantity"));
						list.add(sc);
					}
				}
				return list;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);

		return list;
	}
	
	Set<Integer> getCustomerSuppliedProducts(String customerNo) {
		final Set<Integer> set = new HashSet<Integer>();
		
		String strQuery = "SELECT DISTINCT product_id FROM product_detail "
			+ "WHERE supplier_no=(SELECT supplier_no FROM customer_supplier WHERE customer_no=" + customerNo + ") "
			+ "ORDER BY product_id ";
		
		QueryCallback callback = new QueryCallback() {
			public Object execute(ResultSet rs) throws SQLException {
				while (rs.next()) {
					set.add(rs.getInt("product_id"));
				}
				return set;
			}
		};
		
		JdbcTemplate.doQueryCallback(callback, strQuery);

		return set;
	}
}
