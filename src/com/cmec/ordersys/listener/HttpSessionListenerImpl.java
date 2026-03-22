package com.cmec.ordersys.listener;

import javax.servlet.http.*;

import org.apache.commons.logging.*;

public class HttpSessionListenerImpl implements HttpSessionListener {
	private static Log logger = LogFactory.getLog(HttpSessionListenerImpl.class);
	private static int sessionCount = 0;
	
	public void sessionCreated(HttpSessionEvent se) {
		logger.info("sessionCreated: " + (++sessionCount));
	}
	
	public void sessionDestroyed(HttpSessionEvent se) {
		logger.info("sessionDestroyed: " + (--sessionCount));
	}
}
