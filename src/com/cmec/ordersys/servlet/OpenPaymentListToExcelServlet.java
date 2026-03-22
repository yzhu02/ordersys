/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-9-12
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

import com.cmec.ordersys.beans.CustomerInfo;
import com.cmec.ordersys.so.OpenPaymentItem;
import com.cmec.ordersys.utils.FormatUtils;

public class OpenPaymentListToExcelServlet extends AbstractConnHttpServlet {
	public static String[] COLUMN_NAMES = new String[] {
			"PO Date",
			"Ref",
			"PO No.",
			"Part No.",
			"Ver",
			"Deli.Date",
			"Deli.Qty",
			"Shipment Ref.",
			"Inv.No.",
			"U/P",
			"USD",
	};

	public void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		HttpSession session = request.getSession();
		CustomerInfo custInfo = (CustomerInfo) session.getAttribute("customerInfo");
		if (custInfo == null) {
			response.sendRedirect("/ordersys/unlogin_error.html");
			return;
		}
		
		List<OpenPaymentItem> openPaymentList = (List<OpenPaymentItem>) session.getAttribute("openPaymentList");
		HSSFWorkbook workbook = buildWorkbook(COLUMN_NAMES, openPaymentList);
		response.setContentType("application/vnd.ms-excel");
		workbook.write(response.getOutputStream());
	}

	private HSSFWorkbook buildWorkbook(String[] columnNames, List<OpenPaymentItem> openPaymentList) {
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFSheet sheet = workbook.createSheet("Open Payment List");
		
		HSSFRow headRow = sheet.createRow(0);
		for (short i=0; i<columnNames.length; i++) {
			HSSFCell cell = headRow.createCell(i);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(columnNames[i]);
		}
		
		DateFormat dateFormat = FormatUtils.getDefaultDateFormat();
		for (int i=0; i<openPaymentList.size(); i++) {
			OpenPaymentItem item = openPaymentList.get(i);
			
			HSSFRow row = sheet.createRow(i + 1);
			
			HSSFCell cell = row.createCell((short) 0);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			if (item.getOrderDate() != null) {
				cell.setCellValue(dateFormat.format(item.getOrderDate()));
			} else {
				cell.setCellValue("--");
			}
			
			cell = row.createCell((short) 1);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			if (item.getCustomerOrderNo() != null) {
				cell.setCellValue(item.getCustomerOrderNo());
			} else {
				cell.setCellValue("--");
			}
			
			cell = row.createCell((short) 2);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			if (item.getExportOrderNo() != null) {
				cell.setCellValue(item.getExportOrderNo());
			} else {
				cell.setCellValue("--");
			}
			
			cell = row.createCell((short) 3);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(item.getProductNo());
			
			cell = row.createCell((short) 4);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			if (item.getVersionNo() != null) {
				cell.setCellValue(item.getVersionNo());
			} else {
				cell.setCellValue("--");
			}
			
			cell = row.createCell((short) 5);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(dateFormat.format(item.getOutDate()));
			
			cell = row.createCell((short) 6);
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(item.getRemnantQuantity());
			
			cell = row.createCell((short) 7);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(item.getShipmentRef());
			
			cell = row.createCell((short) 8);
			cell.setCellType(HSSFCell.CELL_TYPE_STRING);
			cell.setCellValue(item.getOutTransportNo());
			
			cell = row.createCell((short) 9);
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(item.getPrice());
			
			cell = row.createCell((short) 10);
			cell.setCellType(HSSFCell.CELL_TYPE_NUMERIC);
			cell.setCellValue(item.getRemnantAmount());
		}
		
		return workbook;
	}
}
