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
<TITLE>未完成定单列表</TITLE>
<META http-equiv=Content-Type content="text/html; charset=gb2312">

<script language=javascript>
function orderDate_onMouseClick() {
	location.href = "UnfinishedPurchaseOrders?req_confirm=y&orderBy=orderDate";
}

function purchaseOrderNo_onMouseClick() {
	location.href = "UnfinishedPurchaseOrders?req_confirm=y&orderBy=purchaseOrderNo";
}

function productNo_onMouseClick() {
	location.href = "UnfinishedPurchaseOrders?req_confirm=y&orderBy=productNo";
}

function deliveryDate_onMouseClick() {
	location.href = "UnfinishedPurchaseOrders?req_confirm=y&orderBy=deliveryDate";
}

function reorderButton_onClick() {
	var orderBy = document.getElementById("orderBy").value;
	var orderType = document.getElementById("orderType").value;
	location.href = "UnfinishedPurchaseOrders?req_confirm=y&orderBy=" + orderBy + "&orderType=" + orderType;
}

function reorder_submit_onClick() {
	var orderBy = document.getElementById("orderBy").value;
	if (orderBy == "----") {
		alert("请选择排序列！");
		return false;
	}
	var orderType = document.getElementById("orderType").value;
	if (orderType == "----") {
		alert("请选择排序类型！");
		return false;
	}
	return true;
}
</script>

</HEAD>

<BODY onload="clock()"><LINK href="global.css" type=text/css rel=stylesheet>
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
	<TR>
		<TD width=9 height=25 rowSpan=3></TD>
		<TD valign=bottom width=380 height=25 rowSpan=3><img border="0" src="images/title.jpg" width="450" height="38"></TD>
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
		<TD width=145 bgColor=#ffeeca>/未完成定单列表:</TD>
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
		<form method="POST" action="/ordersys/UnfinishedPurchaseOrders">
			<input name="req_confirm" type="hidden" value="y">
			
			排序列:		<select size="1" name="orderBy" id="orderBy">
						<option value="----"></option>
						<option <%="orderDate".equals(orderBy) ? "selected" : ""%> value="orderDate">定单日期</option>
						<option <%="purchaseOrderNo".equals(orderBy) ? "selected" : ""%> value="purchaseOrderNo">采购单号</option>
						<option <%="productNo".equals(orderBy) ? "selected" : ""%> value="productNo">零件号</option>
						<option <%="deliveryDate".equals(orderBy) ? "selected" : ""%> value="deliveryDate">要求交期</option>
						<option <%="suppForecastDate".equals(orderBy) ? "selected" : ""%> value="suppForecastDate">确认完成交期</option>
						<option <%="suppConfirmDate".equals(orderBy) ? "selected" : ""%> value="suppConfirmDate">确认操作日期</option>
						</select>&nbsp;&nbsp;&nbsp; 
			排序类型:	<select size="1" name="orderType" id="orderType">
						<option value="----"></option>
						<option <%="ASC".equals(orderType) ? "selected" : ""%> value="ASC">由小到大</option>
						<option <%="DESC".equals(orderType) ? "selected" : ""%> value="DESC">由大到小</option>
						</select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
						
			<input type="submit" value="  重新排序  " name="reorder_submit" onclick="return reorder_submit_onClick()">
		</form>
	</td>
	</tr>
	
	<tr>
	<td><hr/></td>
	</tr>
</table>

<form name="confirmForm" method="POST" action="/ordersys/SuppConfirmUPO">
<TABLE cellSpacing=0 cellPadding=0 width=778 align=center border=0>
<!--	<tr> -->
	<!--
		<td colspan=8>
		排序列:		<select size="1" id="orderBy">
					<option selected value="orderDate">定单日期</option>
					<option value="purchaseOrderNo">采购单号</option>
					<option value="productNo">零件号</option>
					<option value="deliveryDate">要求交期</option>
					</select>&nbsp;&nbsp;&nbsp; 
		排序类型:	<select size="1" id="orderType">
					<option selected value="ASC">由小到大</option>
					<option value="DESC">由大到小</option>
					</select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		<input type="button" value="  重新排序  " id="reorderButton" onclick="reorderButton_onClick()">
		</td>
	-->
	<!--
		<td><img border="0" src="images/reorder.gif" width="16" height="16" onclick="orderDate_onMouseClick()"></td>
		<td><img border="0" src="images/reorder.gif" width="16" height="16" onclick="purchaseOrderNo_onMouseClick()"></td>
		<td><img border="0" src="images/reorder.gif" width="16" height="16" onclick="productNo_onMouseClick()"></td>
		<td></td>
		<td></td>
		<td><img border="0" src="images/reorder.gif" width="16" height="16" onclick="deliveryDate_onMouseClick()"></td>
		<td></td>
		<td></td>
	-->

<!--	</tr> -->
	
	<tr align=left bgcolor="#409dde">
	<th width="15%"><font face="幼圆" color="#FFFFFF" size="3">定单日期</font></th>
	<th width="12%"><font face="幼圆" color="#FFFFFF" size="3">采购单号</font></th>
	<th width="25%"><font face="幼圆" color="#FFFFFF" size="3">零件号</font></th>
	<th width="10%"><font face="幼圆" color="#FFFFFF" size="3">版本号</font></th>
	<th width="8%" align=right><font face="幼圆" color="#FFFFFF" size="3">数量&nbsp;&nbsp;&nbsp;</font></th>
	<th width="11%"><font face="幼圆" color="#FFFFFF" size="3">要求交期</font></th>
	<th width="16%"><font face="幼圆" color="#FF0000" size="3">确认完成交期</font></th>
	<th width="3%"><font face="幼圆" color="#FF0000" size="3"></font></th>
	</tr>

				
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
			
			String href = "UPODetailQry?inx=" + i;
			String aStartTag = "<a href=\"" + href + "\">";
			String aEndTag = "</a>";
			out.print(aStartTag + "<img border=\"0\" src=\"images/edit.gif\" width=\"16\" height=\"16\">"  + aEndTag);
			
			out.println("</font></td>");
		} else {
			out.print(sdf.format(pod.getSuppForecastDate()));
			out.println("</font></td>");
			
			out.print("				<td><font size=\"2\">");
			
			//if (pod.getSuppForecastRemark() != null && !"".equals(pod.getSuppForecastRemark())) {
				String href = "UPODetailQry?inx=" + i;
				String aStartTag = "<a href=\"" + href + "\">";
				String aEndTag = "</a>";
				out.print(aStartTag + "<img border=\"0\" src=\"images/view.gif\" width=\"14\" height=\"12\">"  + aEndTag);
			//}
			
			out.println("</font></td>");
		}
					
		out.println("				</tr>");
	}
	%>
				
	<tr><td align="center" colspan="8"><input type="submit" value="    提交修改    " name="confirm_submit"></td></tr>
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
