<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.text.*" %>
<%@ page import="javax.servlet.jsp.JspWriter" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.data.*" %>
<%@ page import="com.cmec.ordersys.utils.*" %>
<%@ page import="com.cmec.ordersys.so.*" %>
<%@ page import="com.cmec.ordersys.servlet.OpenPaymentListToExcelServlet" %>

<%@ page contentType="text/html; charset=gb2312" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<HTML>
<HEAD>
<TITLE>Open Payment List Result</TITLE>
<META http-equiv=Content-Type content="text/html; charset=gb2312">
</HEAD>

<BODY onload="clock()"><LINK href="global.css" type=text/css rel=stylesheet>
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<TR>
		<TD width=9 height=25 rowSpan=3></TD>
		<TD valign=bottom width=380 height=25 rowSpan=3><img border="0" src="images/title_en.jpg" width="450" height="38"></TD>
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
					<TD width=80><DIV align=right><IMG height=10 src="images/indextop.gif" width=11><a href="introduction.html">Introduction</a></DIV></TD>
				</TR>
			</TABLE>
		</TD>
	</TR>
</TABLE>
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<TR bgColor=#686898>
		<TD width=163 bgColor=#ffeeca>Messrs</TD>
		<TD width=524 bgColor=#ffeeca><%= ((CustomerInfo) session.getAttribute("customerInfo")).getCustomerNo() %></TD>
		<TD width=145 bgColor=#ffeeca>/Open Payment List:</TD>
	</TR>
</TABLE>

<div align="center">

<TABLE cellSpacing=1 cellPadding=1 width=778 border=1>
	<thead>
	<tr align=left bgcolor="#409dde">
	<th width="10%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[0]%></font></th>
	<th width="5%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[1]%></font></th>
	<th width="11%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[2]%></font></th>
	<th width="18%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[3]%></font></th>
	<th width="5%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[4]%></font></th>
	<th width="11%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[5]%></font></th>
	<th width="11%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[6]%></font></th>
	<th width="11%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[7]%></font></th>
	<th width="8%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[8]%></font></th>
	<th width="5%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[9]%></font></th>
	<th width="5%"><font face="幼圆" color="#FFFFFF" size="3"><%=OpenPaymentListToExcelServlet.COLUMN_NAMES[10]%></font></th>
	</tr>
	</thead>
			
	<%
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	List<OpenPaymentItem> openPaymentList = (List<OpenPaymentItem>) session.getAttribute("openPaymentList");
	for (int i=0; i<openPaymentList.size(); i++) {
		if (i % 2 == 0) {
			out.println("				<tr bgcolor=\"#99CCFF\">");
		} else {
			out.println("				<tr bgcolor=\"#FFCCCC\">");
		}
		OpenPaymentItem item = openPaymentList.get(i);
		
		if (item.getOrderDate() != null) {
			JspUtils.writeColAtRow(out, i, sdf.format(item.getOrderDate()));
		} else {
			JspUtils.writeColAtRow(out, i, "--");
		}
		
		JspUtils.writeColAtRowForSpecial(out, i, item.getCustomerOrderNo());
		JspUtils.writeColAtRowForSpecial(out, i, item.getExportOrderNo());
		JspUtils.writeColAtRow(out, i, item.getProductNo());
		JspUtils.writeColAtRowForSpecial(out, i, item.getVersionNo());
		JspUtils.writeColAtRow(out, i, sdf.format(item.getOutDate()));
		JspUtils.writeColAtRow(out, i, String.valueOf(item.getRemnantQuantity()) + "&nbsp;", "right");
		JspUtils.writeColAtRow(out, i, item.getShipmentRef());
		JspUtils.writeColAtRow(out, i, item.getOutTransportNo());
		JspUtils.writeColAtRow(out, i, String.valueOf(item.getPrice())+ "&nbsp;", "right");
		JspUtils.writeColAtRow(out, i, String.valueOf(item.getRemnantAmount())+ "&nbsp;", "right");
		out.println("				</tr>");
	}
	%>
	
	<tr>
		<td colspan="11" align="center">
			<form name="openPaymentListToExcelForm" method="POST" action="OpenPaymentListToExcel">
				<input type="submit" name="submitButton" value="Download As Excel">
			</form>
		</td>
	</tr>

</TABLE>
			
</div>
			
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<tr><td>　</td></tr>
	<tr><td><hr></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><%--Copyright: China Machinery &amp; Equipment Imp.&amp; Exp.Wuxi Co.Ltd.--%></font></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><FONT class=a2 color=#666666><%--Add:No.229 Chang Qing Rd. Wuxi 214005 PR.China--%></FONT></font></td></tr>
	<tr align=center><td><FONT color=#666666 face="Microsoft Sans Serif" size="2"><%--Tel: +86 510 2305249,2325681&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Fax: +86 510 2308684,2300558--%></FONT></td></tr>
</table>

</BODY>
</HTML>
