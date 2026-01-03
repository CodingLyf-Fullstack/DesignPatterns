package com.designpatterns;

/**  Product Interface */
interface Notification_AFP {
    void send(String message);
}

/** Concrete Product */
class EmailNotification_AFP implements Notification_AFP {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsNotification_AFP implements Notification_AFP {
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class WhatsAppNotification_AFP implements Notification_AFP {
    public void send(String message) {
        System.out.println("WhatsApp sent: " + message);
    }
}

/**  Factory Interface */

interface NoficationFactory {
	Notification_AFP createNotification_AFPObject();
}

/**  Concrete Factory */
class EmailNotification_AFPFactory implements NoficationFactory {

	@Override
	public Notification_AFP createNotification_AFPObject() {
		return new EmailNotification_AFP();
	}
}
class SmsNotification_AFPFactory implements NoficationFactory {

	@Override
	public Notification_AFP createNotification_AFPObject() {
		return new SmsNotification_AFP();
	}
}


public class AbstractFactoryPattern_Notification {

	public static void main(String[] args) {
		NoficationFactory emailFactory = new EmailNotification_AFPFactory();
		Notification_AFP emailNotification_AFP = emailFactory.createNotification_AFPObject();
		
		emailNotification_AFP.send("Hello this is for email");
		
		NoficationFactory smsFactory = new SmsNotification_AFPFactory();
		Notification_AFP smsNotification_AFP = smsFactory.createNotification_AFPObject();
		
		smsNotification_AFP.send("Hello this is for sms");
	}
}
