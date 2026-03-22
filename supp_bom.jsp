<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.text.*" %>
<%@ page import="javax.servlet.jsp.JspWriter" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.utils.*" %>

<%@ page contentType="text/html; charset=gb2312" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<HTML>
<HEAD>
<TITLE>供应商BOM列表</TITLE>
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
		<TD width=145 bgColor=#ffeeca>/BOM列表:</TD>
	</TR>
</TABLE>

<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<thead>
		<tr align=left bgcolor="#409dde">
			<th width="21%"><font face="幼圆" color="#FFFFFF" size="3">整机产品号</font></th>
			<th width="7%"><font face="幼圆" color="#DFD0D0" size="2">版本号</font></th>
			<th width="19%"><font face="幼圆" color="#FFFFFF" size="3">整机产品名</font></th>
			<th width="12%"><font face="幼圆" color="#FFFFFF" size="3">修改日期</font></th>
			<th width="24%"><font face="幼圆" color="#FFFFFF" size="3">零件号</font></th>
			<th width="7%"><font face="幼圆" color="#DFD0D0" size="2">版本号</font></th>
			<th width="10%"><font face="幼圆" color="#FFFFFF" size="3">BOM数量</font></th>
		</tr>
	</thead>
	
	<%
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	
	List<BomInfo> bomInfoList = (List<BomInfo>) session.getAttribute("supplierBOM");
	BomInfo binfo = bomInfoList.get(0);
	
	out.println("				<tr>");
	JspUtils.writeColAtRow(out, 0, binfo.getParentProductNo());
	JspUtils.writeColAtRow(out, 0, "&nbsp;&nbsp;" + binfo.getParentVersionNo());
	JspUtils.writeColAtRow(out, 0, binfo.getParentProductName());
	if (binfo.getParentLatestModifyDate() != null) {
		JspUtils.writeColAtRow(out, 0, sdf.format(binfo.getParentLatestModifyDate()));
	}
	JspUtils.writeColAtRow(out, 0, "");
	JspUtils.writeColAtRow(out, 0, "");
	JspUtils.writeColAtRow(out, 0, "");
	out.println("				</tr>");
	
	int latestParentProductId = binfo.getParentProductId();
	for (int i=0; i<bomInfoList.size(); i++) {
		binfo = bomInfoList.get(i);
		if (binfo.getParentProductId() != latestParentProductId) {
			out.println("				<tr>");
			JspUtils.writeColAtRow(out, 0, binfo.getParentProductNo());
			JspUtils.writeColAtRow(out, 0, "&nbsp;&nbsp;" + binfo.getParentVersionNo());
			JspUtils.writeColAtRow(out, 0, binfo.getParentProductName());
			if (binfo.getParentLatestModifyDate() != null) {
				JspUtils.writeColAtRow(out, 0, sdf.format(binfo.getParentLatestModifyDate()));
			}
			JspUtils.writeColAtRow(out, 0, "");
			JspUtils.writeColAtRow(out, 0, "");
			JspUtils.writeColAtRow(out, 0, "");
			out.println("				</tr>");
		}
		if (i % 2 == 0) {
			out.println("				<tr bgcolor=\"#99CCFF\">");
		} else {
			out.println("				<tr bgcolor=\"#FFCCCC\">");
		}
		JspUtils.writeColAtRow(out, i, "");
		JspUtils.writeColAtRow(out, i, "");
		JspUtils.writeColAtRow(out, i, "");
		JspUtils.writeColAtRow(out, i, "");
		JspUtils.writeColAtRow(out, i, binfo.getChildProductNo());
		JspUtils.writeColAtRow(out, i, "&nbsp;&nbsp;" + binfo.getChildVersionNo());
		JspUtils.writeColAtRow(out, i, String.valueOf(binfo.getChildCount()) + "&nbsp;&nbsp;&nbsp;&nbsp;", "right");

		latestParentProductId = binfo.getParentProductId();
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
