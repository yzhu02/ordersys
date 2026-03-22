<%@ page import="java.io.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.text.*" %>
<%@ page import="java.sql.Date" %>
<%@ page import="javax.servlet.jsp.JspWriter" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.po.*" %>
<%@ page import="com.cmec.ordersys.utils.*" %>

<%@ page contentType="text/html;" %>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<script language="javascript" src="clock.js"></script>
<script language="JavaScript" src="calendar.js"></script>
<HTML>
<HEAD>
<TITLE>Open-Order Detail</TITLE>
<META http-equiv=Content-Type content="text/html; charset=gb2312">
</HEAD>

<BODY onload="clock()"><LINK href="global.css" type=text/css rel=stylesheet>
<TABLE cellSpacing=0 cellPadding=0 width=770 align=center border=0>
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
					<TD width=80><DIV align=right><IMG height=10 src="images/indextop.gif" width=11><a href="introduction.html">Introduction</a></DIV></TD>
				</TR>
			</TABLE>
		</TD>
	</TR>
</TABLE>

<TABLE cellSpacing=0 cellPadding=0 width=770 align=center border=0>
	<TR bgColor=#686898>
		<TD width=163 bgColor=#ffeeca>Messrs</TD>
		<TD width=524 bgColor=#ffeeca><%= ((SupplierInfo) session.getAttribute("supplierInfo")).getSupplierName() %></TD>
		<TD width=145 bgColor=#ffeeca>/Open-Order Detail:</TD>
	</TR>
</TABLE>

<%
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
PurchaseOrderDetail pod = (PurchaseOrderDetail) request.getAttribute("upoDetail");
boolean hasAckedByExmek = PurchaseOrderDetail.STATUS_CMEC_ACKED == pod.getStatus();
String fieldDisableAttr = hasAckedByExmek ? "disabled=\"true\"" : "";
//String fieldDisableAttr = "";
String formAction = hasAckedByExmek ? "/ordersys/EnUPOPromiseApplyChange" : "/ordersys/EnUPODetailConfirm";
String submitButtonLabel = hasAckedByExmek ? " Apply Change " : "    Submit    ";
String promptText = hasAckedByExmek ? "<font color=\"#666666\">(Note: ...)</font>" : "";
%>

<form method="POST" action="/ordersys/EnUPODetailConfirm">
<TABLE cellSpacing=4 cellPadding=0 width=778 border=0 align=center>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">Order Date&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="70%"><%=sdf.format(pod.getOrderDate())%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">PO No.&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="70%"><%=pod.getPurchaseOrderNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">Part No.&nbsp;</font></td>
		<td bgcolor="#FFFFCC"  width="70%"><%=pod.getProductNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">Ver.&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="70%"><%=pod.getVersionNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">Quantity&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="70%"><%=pod.getResidualQuantity()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">Delivery Date&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="70%"><%=sdf.format(pod.getDeliveryDate())%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">　</td>
		<td bgcolor="#FFFFCC" width="70%"><input type="hidden" name="detailId" value="<%=pod.getDetailId()%>"></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right"><b><font color="#FF0000" size="2">Ready Date Acknowledgement&nbsp;</font></b></td>
		<td bgcolor="#FFFFCC" width="70%">
		<%String strSuppForecastDate = pod.getSuppForecastDate() == null ? "" : sdf.format(pod.getSuppForecastDate());%>
		<input type="text" name="suppForecastDate" size="19" value="<%=strSuppForecastDate%>" onfocus="calendar()" <%=fieldDisableAttr%> >
		</td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="30%" align="right">
		<font color="#000080" size="3">Comment&nbsp;</font></td>
		<%String strSuppForecastRemark = pod.getSuppForecastRemark() == null ? "" : pod.getSuppForecastRemark();%>
		<td bgcolor="#FFFFCC" width="70%"><textarea rows="5" name="suppForecastRemark" cols="58" <%=fieldDisableAttr%> ><%=strSuppForecastRemark%></textarea>
		</td>
	</tr>
	
	<tr>
		<td align="center" colspan="2"><input type="submit" value="    Submit    " name="confirm_submit" <%=fieldDisableAttr%> >
		</td>
	</tr>

</table>
</form>

<TABLE cellSpacing=2 cellPadding=0 width=774 border=0 align=center>
	<tr align="left">
		<td colspan="5">Supplier Acknowledgement History:</td>
	</tr>
	
	<tr align="left" bgcolor="#CCCCFF">
	<td width="13%"><font color="#000080" size="2">Ready Date Acknowledgement</font></td>
	<td width="13%"><font color="#000080" size="2">Ack Operation Date</font></td>
	<td width="33%"><font color="#000080" size="2">Ack Comment</font></td>
	<td width="8%"><font color="#000080" size="2">State</font></td>
	<td width="33%"><font color="#000080" size="2">EXMEK Comment</font></td>
	</tr>
				
	<%
	String tdStart = "<td><font color=\"#000080\" size=\"2\">";
	String tdEnd = "</font></td>";
	
	List<PurchaseOrderDetail> upoHistoryList = (List<PurchaseOrderDetail>) request.getAttribute("upoHistoryList");
	for (int i=0; i<upoHistoryList.size(); i++) {
		out.println("	<tr align=\"left\" bgcolor=\"#FFFFCC\">");
		PurchaseOrderDetail item = upoHistoryList.get(i);
		out.println("	" + tdStart + sdf.format(item.getSuppForecastDate()) + tdEnd);
		out.println("	" + tdStart + sdf.format(item.getSuppConfirmDate()) + tdEnd);
		out.println("	" + tdStart + item.getSuppForecastRemark() + tdEnd);
		
		String tdTempStart = tdStart;
		int status = item.getStatus();
		if (status == PurchaseOrderDetail.STATUS_CMEC_ACKED)
			tdTempStart = "<td><font color=\"#00FF00\" size=\"2\">";
		else if (status == PurchaseOrderDetail.STATUS_CMEC_REJECTED)
			tdTempStart = "<td><font color=\"#FF0000\" size=\"2\">";
		out.println("	" + tdTempStart + item.getEnStatusText() + tdEnd);
		
		out.println("	" + tdStart + item.getForecastFeedbackRemark() + tdEnd);		
		out.println("	</tr>");
	}
	%>
</TABLE>

<TABLE cellSpacing=0 cellPadding=0 width=770 align=center border=0>
	<tr><td>　</td></tr>
	<tr><td><hr></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2">Copyright: China Machinery &amp; Equipment Imp.&amp; Exp.Wuxi Co.Ltd.</font></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><FONT class=a2 color=#666666>Add:No.229 Chang Qing Rd. Wuxi 214005 PR.China</FONT></font></td></tr>
	<tr align=center><td><FONT color=#666666 face="Microsoft Sans Serif" size="2">Tel: +86 510 2305249,2325681&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Fax: +86 510 2308684,2300558</FONT></td></tr>
</table>

</BODY>
</HTML>
