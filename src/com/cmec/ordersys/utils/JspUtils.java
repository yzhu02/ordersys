package com.cmec.ordersys.utils;

import java.io.IOException;
import javax.servlet.jsp.JspWriter;

public class JspUtils {
	public static void writeColAtRow(JspWriter out, int row, String str) throws IOException {
		writeColAtRow(out, row, str, "");
	}
	
	public static void writeColAtRow(JspWriter out, int row, String str, String tdAlign) throws IOException {
		writeColAtRow(out, row, str, "", "");
	}
	
	public static void writeColAtRow(JspWriter out, int row, String str, String tdAlign, String tdHeight) throws IOException {
		String tdAlignAttr = "";
		if (tdAlign != null && !"".equals(tdAlign)) {
			if (tdAlign.indexOf('=') == -1) {
				tdAlignAttr = " align=\"" + tdAlign + "\"";
			} else {
				tdAlignAttr = tdAlign;
			}
		}
		
		String tdHeightAttr = "";
		if (tdHeight != null && !"".equals(tdHeight)) {
			if (tdHeight.indexOf('=') == -1) {
				tdHeightAttr = " height=\"" + tdHeight + "\"";
			} else {
				tdHeightAttr = tdHeight;
			}
		}
		
		if (row % 2 == 0) {
			out.println("				<td" + tdAlignAttr + tdHeightAttr + "><font face=\"свт╡\" color=\"#800000\" size=\"2\">" + str + "</font></td>");
		} else {
			out.println("				<td" + tdAlignAttr + tdHeightAttr + "><font face=\"свт╡\" color=\"#006600\" size=\"2\">" + str + "</font></td>");
		}
	}
	
	public static void writeColAtRowForSpecial(JspWriter out, int row, Object obj) throws IOException {
		if (obj != null) {
			writeColAtRow(out, row, obj.toString());
		} else {
			writeColAtRow(out, row, "--");
		}
	}
}
