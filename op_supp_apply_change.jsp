<%@ page import="java.text.*" %>
<%@ page import="java.sql.Date" %>
<%@ page import="com.cmec.ordersys.beans.*" %>
<%@ page import="com.cmec.ordersys.po.*" %>

<%@ page contentType="text/html; charset=gb2312" %>

<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>供应商申请修改承诺完成日期</title>
</head>

<body>

<script language=javascript>
function approve_button_onclick() {
	document.getElementById("applyChangeForm").action="/ordersys/ApproveSuppChange";
	return true;
}

function reject_button_onclick() {
	document.getElementById("applyChangeForm").action="/ordersys/RejectSuppChange";
	return true;
}
</script>

<%
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	SuppApplyChangeInfo acInfo = (SuppApplyChangeInfo) session.getAttribute("suppApplyChangeInfo");
%>

<table border="0" width="100%" id="table1" cellspacing="0" cellpadding="0">
	<tr>
		<td>
		<div align="center">
			<table border="0" width="778" id="table3" cellspacing="0" cellpadding="0">
				<tr>
					<td>　</td>
				</tr>
				<tr>
					<td>供应商<b>:<%=acInfo.getSupplierName()%></b>请求修改承诺完成日期：<hr></td>
				</tr>
			</table>
		</div>
		</td>
	</tr>
	<tr>
		<td>

<form name="applyChangeForm" method="POST" action="" id="applyChangeForm">
	<input type=hidden name="UID" value="<%=acInfo.getUid()%>">

	<input type=hidden name="USER_NAME" value="<%=acInfo.getUserName()%>">
	
	<input type=hidden name="SUPPLIER_NO" value="<%=acInfo.getSupplierNo()%>">
	
	<input type=hidden name="PURCHASE_ORDER_NO" value="<%=acInfo.getPurchaseOrderNo()%>">
	<input type=hidden name="ORDER_DATE" value="<%=sdf.format(acInfo.getOrderDate())%>">
	<input type=hidden name="DETAIL_ID" value="<%=acInfo.getDetailId()%>">
	<input type=hidden name="PRODUCT_NO" value="<%=acInfo.getProductNo()%>">
	<input type=hidden name="VERSION_NO" value="<%=acInfo.getVersionNo()%>">
	<input type=hidden name="RESIDUAL_QUANTITY" value="<%=acInfo.getResidualQuantity()%>">
	<input type=hidden name="DELIVERY_DATE" value="<%=sdf.format(acInfo.getDeliveryDate())%>">
	
	<input type=hidden name="SUPP_PROMISE_DATE" value="<%=sdf.format(acInfo.getSuppForecastDate())%>">
	<input type=hidden name="SUPP_CHANGE_REMARK" value="<%=acInfo.getSuppForecastRemark()%>">


<TABLE cellSpacing=4 cellPadding=0 width=778 border=0 align=center id="table2">
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">定单日期&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><%=sdf.format(acInfo.getOrderDate())%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">采购单号&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><%=acInfo.getPurchaseOrderNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">零件号&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><%=acInfo.getProductNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">版本号&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><%=acInfo.getVersionNo()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">数量&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><%=acInfo.getResidualQuantity()%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">要求交期&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><%=sdf.format(acInfo.getDeliveryDate())%></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">　</td>
		<td bgcolor="#FFFFCC" width="75%"></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">
		<font face="幼圆" color="#000080" size="3">确认完成日期</font><font face="幼圆" color="#FF0000" size="3"><b>&nbsp;</b></font></td>
		<td bgcolor="#FFFFCC" width="75%"><b><font color="#FF0000"><%=sdf.format(acInfo.getSuppForecastDate())%></font></b></td>
	</tr>
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right"><font face="幼圆" color="#000080" size="3">说明&nbsp;</font></td>
		<td bgcolor="#FFFFCC" width="75%"><b><font color="#FF00FF"><%=acInfo.getSuppForecastRemark()%></font></b></td>
	</tr>
	
	<tr>
		<td bgcolor="#FFFFCC" width="25%" align="right">　</td>
		<td bgcolor="#FFFFCC" width="75%">　</td>
	</tr>
	
	<tr>
		<td width="100%" align="right" colspan="2"><hr></td>
	</tr>
	
	<tr>
		<td width="25%" align="left">EXMEK用户：</td>
		<td width="75%"><%=acInfo.getUserName()%></td>
	</tr>
	
	<tr>
		<td width="25%" align="left">你的定单管理系统密码：</td>
		<td width="75%"><input type=password name="PASSWORD"></td>
	</tr>
<!--	
	<tr>
		<td width="25%" align="right">你的Exmek邮箱密码：</td>
		<td width="75%"><input type=password name="mailPassword"></td>
	</tr>
-->

	<tr>
		<td align="left" colspan="2">
			<input type="submit" value="同  意" name="approve_button" onclick="return approve_button_onclick()">&nbsp;<font size="2" color="#808080">(系统执行此修改，并回复通知邮件给供应商。)</font>
		</td>
	</tr>

	<tr>
		<td align="left" colspan="2">
			<input type="submit" value="不同意" name="reject_button" onclick="return reject_button_onclick()"><font size="2" color="#808080">(系统不执行此修改。并回复通知邮件给供应商。)</font>
		</td>
	</tr>

</table>
</form>

		</td>
	</tr>
</table>

</body>

</html>