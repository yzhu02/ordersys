<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.text.*" %>
<%@ page import="javax.servlet.jsp.JspWriter" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.data.*" %>
<%@ page import="com.cmec.ordersys.utils.*" %>
<%@ page import="com.cmec.ordersys.so.*" %>

<%@ page contentType="text/html; charset=gb2312" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<HTML>
<HEAD>
<TITLE>Ready Date</TITLE>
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
		<TD width=145 bgColor=#ffeeca>/Ready Date:</TD>
	</TR>
</TABLE>

<div align="center">

<TABLE cellSpacing=1 cellPadding=1 width=778 border=1>
	<thead>
	<tr align=left bgcolor="#409dde">
	<th width="15%"><font face="幼圆" color="#FFFFFF">ORDER NO</font></th>
	<th width="35%"><font face="幼圆" color="#FFFFFF">PART NO</font></th>
	<th width="10%"><font face="幼圆" color="#FFFFFF">REV NO</font></th>
	<th width="10%"><font face="幼圆" color="#FFFFFF">QTY</font></th>
	<th width="15%"><font face="幼圆" color="#FFFFFF">LEAD TIME</font></th>
	<th width="15%"><font face="幼圆" color="#FFFFFF">READY DATE</font></th>
	</tr>
	</thead>
			
	<%
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	List<ReadyDateItem> readyDateItemList = (List<ReadyDateItem>) session.getAttribute("readyDateItemList");
	for (int i=0; i<readyDateItemList.size(); i++) {
		if (i % 2 == 0) {
			out.println("				<tr bgcolor=\"#99CCFF\">");
		} else {
			out.println("				<tr bgcolor=\"#FFCCCC\">");
		}
		ReadyDateItem item = readyDateItemList.get(i);
		JspUtils.writeColAtRow(out, i, item.getOrderNo());
		JspUtils.writeColAtRow(out, i, item.getProductNo());
		JspUtils.writeColAtRow(out, i, item.getVersionNo());
		JspUtils.writeColAtRow(out, i, String.valueOf(item.getQuantity()));
		JspUtils.writeColAtRow(out, i, item.getDeliveryDate());
		if (item.getReadyDate() != null) {
			JspUtils.writeColAtRow(out, i, sdf.format(item.getReadyDate()));
		} else {
			JspUtils.writeColAtRow(out, i, "");
		}
		out.println("				</tr>");
	}
	%>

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
