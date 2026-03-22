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
<TITLE>未完成定单明细</TITLE>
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
		<TD width=145 bgColor=#ffeeca>/未完成定单明细:</TD>
	</TR>
</TABLE>

<%
SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
PurchaseOrderDetail pod = (PurchaseOrderDetail) request.getAttribute("upoDetail");
boolean hasAckedByExmek = PurchaseOrderDetail.STATUS_CMEC_ACKED == pod.getStatus();
//String fieldDisableAttr = hasAckedByExmek ? "disabled=\"true\"" : "";
String fieldDisableAttr = "";
String formAction = hasAckedByExmek ? "/ordersys/UPOPromiseApplyChange" : "/ordersys/UPODetailConfirm";
String submitButtonLabel = hasAckedByExmek ? " 申请修改 " : "    提交    ";
String promptText = hasAckedByExmek ? "<font color=\"#666666\">(注：提交申请之后系统将发送邮件给Exmek相关业务人员，请等候回复。)</font>" : "";
%>

<form method="POST" action="<%=formAction%>">
	<input type=hidden name="detailId" value="<%=pod.getDetailId()%>" >
	
	<input type=hidden name="orderDate" value="<%=pod.getOrderDate()%>" >
	<input type=hidden name="purchaseOrderNo" value="<%=pod.getPurchaseOrderNo()%>" >
	<input type=hidden name="productNo" value="<%=pod.getProductNo()%>" >
	<input type=hidden name="versionNo" value="<%=pod.getVersionNo()%>" >
	<input type=hidden name="residualQuantity" value="<%=pod.getResidualQuantity()%>" >
	<input type=hidden name="deliveryDate" value="<%=pod.getDeliveryDate()%>" >
	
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
		<td bgcolor="#FFFFCC" width="18%" align="right"></td>
		<td bgcolor="#FFFFCC" width="82%"></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right"><b><font face="幼圆" color="#FF0000" size="3">确认完成日期&nbsp;</font></b></td>
		<td bgcolor="#FFFFCC" width="82%">
		<%String strSuppForecastDate = pod.getSuppForecastDate() == null ? "" : sdf.format(pod.getSuppForecastDate());%>
		<input type="text" name="suppForecastDate" size="19" value="<%=strSuppForecastDate%>" onfocus="calendar()" <%=fieldDisableAttr%> >
		</td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="18%" align="right">
		<font face="幼圆" color="#000080" size="3">说明&nbsp;</font></td>
		<%String strSuppForecastRemark = pod.getSuppForecastRemark() == null ? "" : pod.getSuppForecastRemark();%>
		<td bgcolor="#FFFFCC" width="82%">
		<textarea rows="5" name="suppForecastRemark" cols="58" <%=fieldDisableAttr%> ><%=strSuppForecastRemark%></textarea>
		</td>
	</tr>
	
	<tr>
		<td align="center" colspan="2"><input type="submit" value="<%=submitButtonLabel%>" name="submit_button" <%=fieldDisableAttr%> >
		<%=promptText%>
		</td>
	</tr>

</table>
</form>

<TABLE cellSpacing=2 cellPadding=0 width=774 border=0 align=center>
	<tr align="left">
		<td colspan="5">供应商确认历史记录:</td>
	</tr>
	
	<tr align="left" bgcolor="#CCCCFF">
	<td width="13%"><font color="#000080" size="2">确认完成日期</font></td>
	<td width="13%"><font color="#000080" size="2">确认操作日期</font></td>
	<td width="33%"><font color="#000080" size="2">确认说明</font></td>
	<td width="8%"><font color="#000080" size="2">状态</font></td>
	<td width="33%"><font color="#000080" size="2">EXMEK说明信息</font></td>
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
		out.println("	" + tdTempStart + item.getStatusText() + tdEnd);
		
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
