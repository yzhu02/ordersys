package com.cmec.ordersys;


public interface OrderSysConstants {
	int OUT_TRANSPORT_STATUS_NORMAL 	= 0;
	int OUT_TRANSPORT_STATUS_PREOUT 	= -1;
	int OUT_TRANSPORT_STATUS_COMMITTED 	= 1;
	int OUT_TRANSPORT_STATUS_ACKED      = 2;
	int OUT_TRANSPORT_STATUS_REJECTED   = -2;

	int WITHDRAW_STATUS_NORMAL = 0;
	int WITHDRAW_STATUS_DISABLE = -1;
}
