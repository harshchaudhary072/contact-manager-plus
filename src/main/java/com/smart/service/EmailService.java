package com.smart.service;

import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

	 public boolean sendEmail(String subject, String message, String to){
	        //rest of the code....

	        boolean f = false;

	        String from = "kumarharshmsdfan@gmail.com";
	        //variable for gmail
	        String host = "smtp.gmail.com";

	        //get the system properties
	        Properties properties = System.getProperties();
	        System.out.println("PROPERTIES "+properties);

	        //setting important information to properties object

	        //host set
	        properties.put("mail.smtp.host", host);
	        properties.put("mail.smtp.port", "465");
	        properties.put("mail.smtp.ssl.enable", "true");
	        properties.put("mail.smtp.auth", "true");

	        //Step1:  to get the session object
	        Session session = Session.getInstance(properties, new Authenticator() {

	            @Override
	            protected PasswordAuthentication getPasswordAuthentication() {
	                return new PasswordAuthentication("kumarharshmsdfan@gmail.com", "pgcmzdtkzehgeweg");
	            }

	        });

	        session.setDebug(true);

	        //Step2: compose the message [text,audio,video,etc...]
	        MimeMessage m = new MimeMessage(session);

	        try {
	            //from email
	            m.setFrom(from);

	            //adding recepient to message
	            m.addRecipient(Message.RecipientType.TO, new InternetAddress(to));

	            //adding subject to message
	            m.setSubject(subject);

	   			//adding text to message
	  			//m.setText(message);
	            
	            m.setContent(message,"text/html");

	            //attachment...
	            //file path
//	            String path = "C:\\Users\\HP\\Desktop\\msd.jpg";
	//
//	            MimeMultipart mimeMultipart = new MimeMultipart();
//	            //text
//	            MimeBodyPart textMime = new MimeBodyPart();
//	            //file
//	            MimeBodyPart fileMime = new MimeBodyPart();
//	            try {
//	                textMime.setText(message);
	//
//	                File file = new File(path);
//	                fileMime.attachFile(file);
	//
	//
//	                mimeMultipart.addBodyPart(textMime);
//	                mimeMultipart.addBodyPart(fileMime);


//	            }
//	            catch (Exception e) {
//	                e.printStackTrace();
//	            }


	            //m.setContent(mimeMultipart);

	            //send

	            //Step3: send the message using TRANSPORT  class
	            Transport.send(m);

	            System.out.println("Sent successfully ....!!!");
	            f=true;

	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        return f;
      }
}
