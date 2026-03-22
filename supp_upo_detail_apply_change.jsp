<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.text.*" %>
<%@ page import="java.sql.Date" %>
<%@ page import="javax.servlet.jsp.JspWriter" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.po.*" %>
<%@ page import="com.cmec.ordersys.utils.*" %>

<%@ page contentType="text/html; charset=gb2312" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<script language="JavaScript" src="calendar.js"></script>
<HTML>
<HEAD>
<TITLE>未完成定单明细-申请修改承诺日期</TITLE>
<META http-equiv=Content-Type content="text/html; charset=gb2312">
</HEAD>

<BODY onload="clock()"><LINK href="global.css" type=text/css rel=stylesheet>
<TABLE cellSpacing=0 cellPadding=0 width=770 align=center border=0>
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
		<TD align=right width=9 bgColor=#409dde>
		<IMG height=27 src="images/toplistend.gif" width=6></TD>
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

<TABLE cellSpacing=0 cellPadding=0 width=770 align=center border=0>
	<TR bgColor=#686898>
		<TD width=163 bgColor=#ffeeca>Messrs</TD>
		<TD width=524 bgColor=#ffeeca><%= ((SupplierInfo) session.getAttribute("supplierInfo")).getSupplierName() %></TD>
		<TD width=145 bgColor=#ffeeca>/未完成定单明细-申请修改承诺日期:</TD>
	</TR>
</TABLE>

<%
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
PurchaseOrderDetail pod = (PurchaseOrderDetail) request.getAttribute("upoDetail");
%>


<form method="POST" action="/ordersys/UPODetailConfirm">
<TABLE cellSpacing=4 cellPadding=0 width=778 border=0 align=center>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">定单日期&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="82%"><%=sdf.format(pod.getOrderDate())%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">采购单号&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="82%"><%=pod.getPurchaseOrderNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">零件号&nbsp;</font></td>
		<td bgcolor="#FFFFCC"  width="82%"><%=pod.getProductNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">版本号&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="82%"><%=pod.getVersionNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">数量&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="82%"><%=pod.getResidualQuantity()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">要求交期&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="82%"><%=sdf.format(pod.getDeliveryDate())%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">　</td>
		<td bgcolor="#FFFFCC" width="82%"><input type="hidden" name="detailId" value="<%=pod.getDetailId()%>"></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right"><b><font face="幼圆" color="#FF0000" size="3">确认完成日期&nbsp;</font></b></td>
		<td bgcolor="#FFFFCC" width="82%">
		<%String strSuppForecastDate = pod.getSuppForecastDate() == null ? "" : sdf.format(pod.getSuppForecastDate());%>
		<input type="text" name="suppForecastDate" size="19" value="<%=strSuppForecastDate%>" onfocus="calendar()">
		</td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">说明&nbsp;</font></td>
		<%String strSuppForecastRemark = pod.getSuppForecastRemark() == null ? "" : pod.getSuppForecastRemark();%>
		<td bgcolor="#FFFFCC" width="82%">
		<textarea rows="5" name="suppForecastRemark" cols="58"><%=strSuppForecastRemark%></textarea>
		</td>
	</tr>
	
	<tr>
		<td align="center" colspan="2"><input type="submit" value="    提交    " name="confirm_submit"></td>
	</tr>

</table>
</form>

<TABLE cellSpacing=0 cellPadding=0 width=770 align=center border=0>
	<tr><td>　</td></tr>
	<tr><td><hr></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2">Copyright: China Machinery &amp; Equipment Imp.&amp; Exp.Wuxi Co.Ltd.</font></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><FONT class=a2 color=#666666>Add:No.229 Chang Qing Rd. Wuxi 214005 PR.China</FONT></font></td></tr>
	<tr align=center><td><FONT color=#666666 face="Microsoft Sans Serif" size="2">Tel: +86 510 2305249,2325681&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Fax: +86 510 2308684,2300558</FONT></td></tr>
</table>

</BODY>
</HTML>
