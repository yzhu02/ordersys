<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.text.*" %>
<%@ page import="javax.servlet.jsp.JspWriter" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.po.*" %>
<%@ page import="com.cmec.ordersys.utils.*" %>

<%@ page contentType="text/html; charset=gb2312" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<HTML>
<HEAD>
<TITLE>定单履约报表</TITLE>
<META http-equiv=Content-Type content="text/html; charset=gb2312">
</HEAD>

<BODY onload="clock()"><LINK href="global.css" type=text/css rel=stylesheet>
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<TR>
		<TD width=9 height=25 rowSpan=3></TD>
		<TD valign=bottom width=380 height=25 rowSpan=3><img border="0" src="images/title.jpg" width="450" height="38"></TD>
	</tr>
	<TR>
		<TD align=right width=150 rowSpan=2></TD>
		<TD align=right colSpan=4 height=41></TD>
	</tr>
	<TR>
		<TD align=right width=49 bgColor=#409dde><DIV align=left><IMG height=27 src="images/topliststart.gif" width=38></DIV></TD>

		<TD id="clock" align=left width=124 bgColor=#409dde>　</TD>
		<TD align=right width=9 bgColor=#409dde><IMG height=27 src="images/toplistend.gif" width=6></TD>
	</tr>
	<TR vAlign=center bgColor=#409dde>
		<TD colSpan=7>
			<TABLE cellSpacing=0 cellPadding=0 width=769 align=left border=0>
				<TR>
					<TD vAlign=center width=154><IMG height=25 src="images/list01.gif" width=130></TD>
					<TD vAlign=center width=80><DIV align=right>　</DIV></TD>
					<TD width=80></TD>
					<TD width=80></TD>
					<TD width=80></TD>
					<TD width=80></TD>
					<TD width=80><DIV align=right><IMG height=10 src="images/indextop.gif" width=11><a href="introduction.html">简介</a></DIV></TD>
				</TR>
			</TABLE>
		</TD>
	</TR>
</TABLE>
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<TR bgColor=#686898>
		<TD width=163 bgColor=#ffeeca>Messrs</TD>
		<TD width=524 bgColor=#ffeeca><%= ((SupplierInfo) session.getAttribute("supplierInfo")).getSupplierName() %></TD>
		<TD width=145 bgColor=#ffeeca>/定单履约报表:</TD>
	</TR>
</TABLE>

<TABLE align=center border=1 cellSpacing=1 cellPadding=0 width=778 bordercolorlight="#008080" bordercolordark="#FFFFFF">
	<thead>
	<tr align=left bgcolor="#409dde">
	<th width="9%"><font face="幼圆" color="#FFFFFF" size="3">定单日期</font></th>
	<th width="9%"><font face="幼圆" color="#FFFFFF" size="3">采购单号</font></th>
	<th width="23%"><font face="幼圆" color="#FFFFFF" size="3">零件号</font></th>
	<th width="4%"><font face="幼圆" color="#FFFFFF" size="3">版本号</font></th>
	<th width="38%"><font face="幼圆" color="#FFFFFF" size="3">要求交货日期/数量/确认完成日期/确认日期</font></th>
	<th width="17%"><font face="幼圆" color="#FFFFFF" size="3">实际入库日期/数量</font></th>
	</tr>
	</thead>
				
	<%
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	List<SuppFulfillment> suppFulfillments = (List<SuppFulfillment>) session.getAttribute("suppFulfillments");
	SuppFulfillment fulfillment;
	for (int i=0; i<suppFulfillments.size(); i++) {
		if (i % 2 == 0) {
			out.println("				<tr bgcolor=\"#99CCFF\">");
		} else {
			out.println("				<tr bgcolor=\"#FFCCCC\">");
		}
		fulfillment = suppFulfillments.get(i);
		List<PurchaseOrderDetail> podList = fulfillment.getPurchaseOrderDetailList();
		List<DateQuantityVal> sedqList = fulfillment.getStorehouseEntryDateQuantityList();
		PurchaseOrderDetail pod = podList.get(0);
		JspUtils.writeColAtRow(out, i, sdf.format(pod.getOrderDate()), "valign=top");
		JspUtils.writeColAtRow(out, i, pod.getPurchaseOrderNo(), "valign=top");
		JspUtils.writeColAtRow(out, i, pod.getProductNo(), "valign=top");
		JspUtils.writeColAtRow(out, i, pod.getVersionNo(), "valign=top");
		
		String colVal = sdf.format(pod.getDeliveryDate());
		colVal += "/" + pod.getReqQuantity();
		if (pod.getSuppForecastDate() != null) {
			colVal += "/" + sdf.format(pod.getSuppForecastDate());
		} else {
			colVal += "/" + "--";
		}
		if (pod.getSuppConfirmDate() != null) {
			colVal += "/" + sdf.format(pod.getSuppConfirmDate());
		} else {
			colVal += "/" + "--";
		}
		for (int j=1; j<podList.size(); j++) {
			pod = podList.get(j);
			colVal += "<br>";
			colVal += sdf.format(pod.getDeliveryDate());
			colVal += "/" + pod.getReqQuantity();
			if (pod.getSuppForecastDate() != null) {
				colVal += "/" + sdf.format(pod.getSuppForecastDate());
			} else {
				colVal += "/" + "--";
			}
			if (pod.getSuppConfirmDate() != null) {
				colVal += "/" + sdf.format(pod.getSuppConfirmDate());
			} else {
				colVal += "/" + "--";
			}
		}
		JspUtils.writeColAtRow(out, i, colVal);
		
		colVal = "";
		if (sedqList != null) {
			DateQuantityVal dqVal = sedqList.get(0);
			if (dqVal != null) {
				colVal = sdf.format(dqVal.getDate());
				colVal += "/" + dqVal.getQuantity();
				for (int j=1; j<sedqList.size(); j++) {
					dqVal = sedqList.get(j);
					colVal += "<br>";
					colVal += sdf.format(dqVal.getDate());
					colVal += "/" + dqVal.getQuantity();
				}
			}
		}
		JspUtils.writeColAtRow(out, i, colVal);
		
		out.println("				</tr>");
	}
	%>
</TABLE>
			
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<tr><td>　</td></tr>
	<tr><td><hr></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2">Copyright: China Machinery &amp; Equipment Imp.&amp; Exp.Wuxi Co.Ltd.</font></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><FONT class=a2 color=#666666>Add:No.229 Chang Qing Rd. Wuxi 214005 PR.China</FONT></font></td></tr>
	<tr align=center><td><FONT color=#666666 face="Microsoft Sans Serif" size="2">Tel: +86 510 2305249,2325681&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Fax: +86 510 2308684,2300558</FONT></td></tr>
</table>

</BODY>
</HTML>
