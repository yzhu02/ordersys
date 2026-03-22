<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<HTML>
<HEAD>
<TITLE>供应商界面</TITLE>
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
		<TD width=163 bgColor=#ffeeca></TD>
		<TD width=524 bgColor=#ffeeca><DIV align=center></DIV></TD>
		<TD width=145 bgColor=#ffeeca>　</TD>
	</TR>
</TABLE>

<div align="center">

<table border="0" cellpadding="4" cellSpacing=4 bgcolor="#FFFFCC" width="778">
	<tr><td bgcolor="#CCFFFF"><a href="UnfinishedPurchaseOrders"><font size="4">未完成定单列表</font></a></td></tr>
	<tr>
		<td bgcolor="#FFCCCC"><a href="UnfinishedPurchaseOrders?req_confirm=y">
		<font size="4">未完成定单确认</font></a>
		<%
			Boolean attrHasSupplierUnforecasted = (Boolean) session.getAttribute("hasSupplierUnforecasted");
			if (attrHasSupplierUnforecasted != null && attrHasSupplierUnforecasted.booleanValue() == true) {
				out.println("			<img align=\"bottom\" border=\"0\" src=\"images/exclam.gif\" width=\"25\" height=\"25\">");
			}
		%>
		</td>
	</tr>
	<tr><td bgcolor="#CCFFFF"><a href="SuppBOM"><font size="4">BOM列表</font></a></td></tr>
	<tr><td bgcolor="#FFCCCC"><a href="SuppFulfillment"><font size="4">定单履约报表</font></a></td></tr>
<%--
	<tr><td bgcolor="#CCFFFF"><a href="pullin_his_req.html"><font size="4">历史入库查询</font></a></td></tr>
	<tr><td bgcolor="#FFCCCC"><a href="pullin_consumption_req.html"><font size="4">CMEC入库及历史消耗查询</font></a></td></tr>
--%>
</table>

</div>

<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<tr><td>　</td></tr>
	<tr><td><hr></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2">Copyright: China Machinery &amp; Equipment Imp.&amp; Exp.Wuxi Co.Ltd.</font></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><FONT class=a2 color=#666666>Add:No.229 Chang Qing Rd. Wuxi 214005 PR.China</FONT></font></td></tr>
	<tr align=center><td><FONT color=#666666 face="Microsoft Sans Serif" size="2">Tel: +86 510 2305249,2325681&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Fax: +86 510 2308684,2300558</FONT></td></tr>
</table>

</BODY>
</HTML>