/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-14
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.servlet;

import java.io.IOException;
import java.text.DateFormat;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import com.cmec.ordersys.beans.SupplierInfo;
import com.cmec.ordersys.po.PurchaseOrderDetail;
import com.cmec.ordersys.utils.FormatUtils;

public class UnfinishedPurchaseOrdersToExcelServlet extends AbstractConnHttpServlet {
	public static final String[] COLUMN_NAMES = new String[] {
		"采购单号",
		"零件号",
		"零件名称",
		"数量",
		"交货日期",
	};
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		SupplierInfo suppInfo = (SupplierInfo) session.getAttribute("supplierInfo");
		if (suppInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		List<PurchaseOrderDetail> unfinishedPurchaseOrders = (List<PurchaseOrderDetail>) session.getAttribute("unfinishedPurchaseOrders");
		HSSFWorkbook workbook = buildWorkbook(COLUMN_NAMES, unfinishedPurchaseOrders);
		response.setContentType("application/vnd.ms-excel");
		workbook.write(response.getOutputStream());
	}

	private HSSFWorkbook buildWorkbook(String[] columnNames, List<PurchaseOrderDetail> unfinishedPurchaseOrders) {
		HSSFWorkbook workbook = new HSSFWorkbook();
		String sheetName = "未完成定单列表";
		HSSFSheet sheet = workbook.createSheet();
		workbook.setSheetName(0, sheetName, HSSFWorkbook.ENCODING_UTF_16);
		
		HSSFRow headRow = sheet.createRow(0);
		for (short i=0; i<columnNames.length; i++) {
			HSSFCell cell = headRow.createCell(i);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setEncoding(HSSFCell.ENCODING_UTF_16);
			cell.setCellValue(columnNames[i]);
		}
		
		DateFormat dateFormat = FormatUtils.getDefaultDateFormat();
		for (int i=0; i<unfinishedPurchaseOrders.size(); i++) {
			PurchaseOrderDetail item = unfinishedPurchaseOrders.get(i);
			
			HSSFRow row = sheet.createRow(i + 1);
			
			HSSFCell cell = row.createCell((short) 0);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(item.getPurchaseOrderNo());
			
			cell = row.createCell((short) 1);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(item.getProductNo());
			
			cell = row.createCell((short) 2);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setEncoding(HSSFCell.ENCODING_UTF_16);
			cell.setCellValue(item.getProductName());
			
			cell = row.createCell((short) 3);
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(item.getResidualQuantity());
			
			cell = row.createCell((short) 4);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(dateFormat.format(item.getDeliveryDate()));
		}
		
		return workbook;
	}
}
