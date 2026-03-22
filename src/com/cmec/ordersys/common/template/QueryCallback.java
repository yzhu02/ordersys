/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-29
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.common.template;

import java.sql.ResultSet;
import java.sql.SQLException;


public interface QueryCallback {
	Object execute(ResultSet rs) throws SQLException;
}
