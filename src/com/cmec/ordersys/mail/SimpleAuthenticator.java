package com.cmec.ordersys.mail;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;

public class SimpleAuthenticator extends Authenticator {
	private PasswordAuthentication pwdAuth;
	
	public SimpleAuthenticator(String user, String pwd) {
		pwdAuth = new PasswordAuthentication(user, pwd);
	}
	
	@Override
	protected PasswordAuthentication getPasswordAuthentication() {
		return pwdAuth;
	}
}