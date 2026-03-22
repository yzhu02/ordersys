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
<TITLE>Open-Order List</TITLE>
<META http-equiv=Content-Type content="text/html; charset=gb2312">
</HEAD>

<script language=javascript>
function reorderButton_onClick() {
	var orderBy = document.getElementById("orderBy").value;
	var orderType = document.getElementById("orderType").value;
	location.href = "EnUnfinishedPurchaseOrders?req_confirm=y&orderBy=" + orderBy + "&orderType=" + orderType;
}

function reorder_submit_onClick() {
	var orderBy = document.getElementById("orderBy").value;
	if (orderBy == "----") {
		alert("Please select ORDER BY column!");
		return false;
	}
	var orderType = document.getElementById("orderType").value;
	if (orderType == "----") {
		alert("Please select SORT TYPE!");
		return false;
	}
	return true;
}
</script>

<BODY onload="clock()"><LINK href="global.css" type=text/css rel=stylesheet>
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<TR>
		<TD width=9 height=25 rowSpan=3></TD>
		<TD valign=bottom width=380 height=25 rowSpan=3><img border="0" src="images/title_en.jpg" width="450" height="38"></TD>
	</TR>
	<TR>
		<TD align=right width=150 rowSpan=2></TD>
		<TD align=right colSpan=4 height=41></TD>
	</TR>
	<TR>
		<TD align=right width=49 bgColor=#409dde><DIV align=left><IMG height=27 src="images/topliststart.gif" width=38></DIV></TD>
		<TD id="clock" align=left width=124 bgColor=#409dde>　</TD>
		<TD align=right width=9 bgColor=#409dde><IMG height=27 src="images/toplistend.gif" width=6></TD>
	</TR>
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
		<TD width=524 bgColor=#ffeeca><%= ((SupplierInfo) session.getAttribute("supplierInfo")).getSupplierName() %></TD>
		<TD width=145 bgColor=#ffeeca>/Open-Order List:</TD>
	</TR>
</TABLE>

<table cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<tr><td>　</td></tr>
	<tr>
	<td>
	<%
		String orderBy = request.getParameter("orderBy");
		String orderType = request.getParameter("orderType");
	%>
		<form method="POST" action="/ordersys/EnUnfinishedPurchaseOrders">
			<input name="req_confirm" type="hidden" value="y">
			
			ORDER BY:		<select size="1" name="orderBy" id="orderBy">
						<option value="----"></option>
						<option <%="orderDate".equals(orderBy) ? "selected" : ""%> value="orderDate">Order Date</option>
						<option <%="purchaseOrderNo".equals(orderBy) ? "selected" : ""%> value="purchaseOrderNo">Order No</option>
						<option <%="productNo".equals(orderBy) ? "selected" : ""%> value="productNo">Part No</option>
						<option <%="deliveryDate".equals(orderBy) ? "selected" : ""%> value="deliveryDate">Delivery Date</option>
						<option <%="suppForecastDate".equals(orderBy) ? "selected" : ""%> value="suppForecastDate">Ready Date</option>
						<option <%="suppConfirmDate".equals(orderBy) ? "selected" : ""%> value="suppConfirmDate">Confirming Date</option>
						</select>&nbsp;&nbsp;&nbsp; 
			ORDER TYPE:	<select size="1" name="orderType" id="orderType">
						<option value="----"></option>
						<option <%="ASC".equals(orderType) ? "selected" : ""%> value="ASC">ASC</option>
						<option <%="DESC".equals(orderType) ? "selected" : ""%> value="DESC">DESC</option>
						</select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						
			<input type="submit" value="  Reorder  " name="reorder_submit" onclick="return reorder_submit_onClick()">
		</form>
	</td>
	</tr>
	
	<tr>
	<td><hr/></td>
	</tr>
</table>

<form name="confirmForm" method="POST" action="EnSuppConfirmUPO">
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<thead>
	<tr align=left bgcolor="#409dde">
	<th width="15%"><font color="#FFFFFF" size="3">Order Date</font></th>
	<th width="12%"><font color="#FFFFFF" size="3">Order No</font></th>
	<th width="25%"><font color="#FFFFFF" size="3">Part No</font></th>
	<th width="10%"><font color="#FFFFFF" size="3">Version</font></th>
	<th width="8%" align=right><font color="#FFFFFF" size="3">Quantity&nbsp;&nbsp;&nbsp;</font></th>
	<th width="11%"><font color="#FFFFFF" size="3">Delivery Date</font></th>
	<th width="16%"><font color="#FF0000" size="3">Ready Date Acknowledgement</font></th>
	<th width="3%"><font face="幼圆" color="#FF0000" size="3"></font></th>
	</tr>
	</thead>
				
	<%
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	List<PurchaseOrderDetail> unfinishedPurchaseOrders = (List<PurchaseOrderDetail>) session.getAttribute("unfinishedPurchaseOrders");
	for (int i=0; i<unfinishedPurchaseOrders.size(); i++) {
		if (i % 2 == 0) {
			out.println("				<tr bgcolor=\"#99CCFF\" height=\"21\">");
		} else {
			out.println("				<tr bgcolor=\"#FFCCCC\" height=\"21\">");
		}
		PurchaseOrderDetail pod = unfinishedPurchaseOrders.get(i);
		JspUtils.writeColAtRow(out, i, sdf.format(pod.getOrderDate()));
		JspUtils.writeColAtRow(out, i, pod.getPurchaseOrderNo());
		JspUtils.writeColAtRow(out, i, pod.getProductNo());
		JspUtils.writeColAtRow(out, i, "&nbsp;&nbsp;" + pod.getVersionNo());
		JspUtils.writeColAtRow(out, i, String.valueOf(pod.getResidualQuantity()) + "&nbsp;&nbsp;&nbsp;&nbsp;", "right");
		JspUtils.writeColAtRow(out, i, sdf.format(pod.getDeliveryDate()));
					
		out.print("				<td><font size=\"2\">");
		int detailStatus = pod.getStatus();
		if (detailStatus != PurchaseOrderDetail.STATUS_CMEC_ACKED) {
			out.print("<input type=\"text\" name=\"" + pod.getDetailId() + "\" size=\"14\" onfocus=\"calendar()\"");
			Date suppForecastDate = pod.getSuppForecastDate();
			if (suppForecastDate != null && Calendar.getInstance().getTime().before(suppForecastDate)) {
				if (detailStatus != PurchaseOrderDetail.STATUS_CMEC_REJECTED) {
					out.print("value=\"" + sdf.format(suppForecastDate) + "\"");
				}
			}
			out.print(">");
			out.println("</font></td>");
			
			out.print("				<td><font size=\"2\">");
			
			String href = "EnUPODetailQry?inx=" + i;
			String aStartTag = "<a href=\"" + href + "\">";
			String aEndTag = "</a>";
			out.print(aStartTag + "<img border=\"0\" src=\"images/edit.gif\" width=\"16\" height=\"16\">"  + aEndTag);
			
			out.println("</font></td>");
		} else {
			out.print(sdf.format(pod.getSuppForecastDate()));
			out.println("</font></td>");
			
			out.print("				<td><font size=\"2\">");
			
			//if (pod.getSuppForecastRemark() != null && !"".equals(pod.getSuppForecastRemark())) {
				String href = "EnUPODetailQry?inx=" + i;
				String aStartTag = "<a href=\"" + href + "\">";
				String aEndTag = "</a>";
				out.print(aStartTag + "<img border=\"0\" src=\"images/view.gif\" width=\"14\" height=\"12\">"  + aEndTag);
			//}

			out.println("</font></td>");
		}
					
		out.println("				</tr>");
	}
	%>
				
	<tr><td align="center" colspan="8"><input type="submit" value="    Submit    " name="confirm_submit"></td></tr>
</TABLE>
</form>
			
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<tr><td>　</td></tr>
	<tr><td><hr></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2">Copyright: China Machinery &amp; Equipment Imp.&amp; Exp.Wuxi Co.Ltd.</font></td></tr>
	<tr align=center><td><font face="Microsoft Sans Serif" size="2"><FONT class=a2 color=#666666>Add:No.229 Chang Qing Rd. Wuxi 214005 PR.China</FONT></font></td></tr>
	<tr align=center><td><FONT color=#666666 face="Microsoft Sans Serif" size="2">Tel: +86 510 2305249,2325681&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Fax: +86 510 2308684,2300558</FONT></td></tr>
</table>

</BODY>
</HTML>
