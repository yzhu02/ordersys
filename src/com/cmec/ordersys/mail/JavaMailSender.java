/* Wuxi Exmek Co.LTD All Rights Reserved
 * Create Date: 2006-11-13
 * Author: ZhuYanfeng
 */

package com.cmec.ordersys.mail;

import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.Message.RecipientType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class JavaMailSender {
	
	private Log log = LogFactory.getLog(JavaMailSender.class);
	
	private String host;
	private String userName;
	private String password;
	
	private String from;
	private String fromLabel;
	
	public static JavaMailSender getSystemMailSender() {
		return getMailSender("SYSTEM", "SYSTEM", "SYSTEM@exmek.com", "SYSTEM");
	}
	
	public static JavaMailSender getMailSender(String userName, String pwd, String fromAddr) {
		return getMailSender(userName, pwd, fromAddr, userName);
	}
	
	public static JavaMailSender getMailSender(String userName, String pwd, String fromAddr, String fromLabel) {
		JavaMailSender sender = new JavaMailSender();
		sender.setHost("218.90.137.138");
		sender.setUserName(userName);
		sender.setPassword(pwd);
		sender.setFrom(fromAddr);
		sender.setFromLabel(fromLabel);
		return sender;
	}
	
	public void sendMail(String content, String contentType, String subject, String[] to, String[] cc) {
		if (to == null) {
			log.error("Cannot send mail because field of 'TO' is null!");
			return;
		}
		
		Properties properties = new Properties();
		properties.put("mail.host", host);
		properties.put("mail.transport.protocol", "smtp");
		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.auth", "true");
		
		Authenticator authenticator = new SimpleAuthenticator(userName, password);
		
		Session session = Session.getDefaultInstance(properties, authenticator);
		Transport transport = null;
		try {
			MimeMessage message = new MimeMessage(session);
			InternetAddress fromAddr = new InternetAddress(from, fromLabel);
			message.setFrom(fromAddr);
			InternetAddress[] toAddr = new InternetAddress[to.length];
			for (int i=0; i<to.length; i++) {
				toAddr[i] = new InternetAddress(to[i]);
			}
			message.setRecipients(RecipientType.TO, toAddr);
			if (cc != null) {
				InternetAddress[] ccAddr = new InternetAddress[cc.length];
				for (int i=0; i<cc.length; i++) {
					ccAddr[i] = new InternetAddress(cc[i]);
				}
				message.setRecipients(RecipientType.CC, ccAddr);
			}
			
			
			message.setSubject(subject);
			message.setSentDate(new Date());
			
			MimeMultipart body = new MimeMultipart();
			
			MimeBodyPart bodyPart = new MimeBodyPart();
			bodyPart.setContent(content, contentType);
			body.addBodyPart(bodyPart);
			message.setContent(body);
			
			message.saveChanges();
			
			transport = session.getTransport("smtp");
			transport.send(message);
		} catch (NoSuchProviderException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (MessagingException e) {
			e.printStackTrace();
		} finally {
			if (transport != null) {
				try {
					transport.close();
				} catch (MessagingException e) {
				}
			}
		}
	}
	
	public void setHost(String host) {
		this.host = host;
	}
	
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public void setFrom(String from) {
		this.from = from;
	}
	
	public void setFromLabel(String fromLabel) {
		this.fromLabel = fromLabel;
	}
}