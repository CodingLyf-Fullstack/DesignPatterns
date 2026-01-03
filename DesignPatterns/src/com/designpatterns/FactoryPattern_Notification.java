package com.designpatterns;

/** Product Interface */
interface Notification {
	void send(String message);
}

/** Concrete Product */
class EmailNotification implements Notification {
	public void send(String message) {
		System.out.println("Email sent: " + message);
	}
}

class SmsNotification implements Notification {
	public void send(String message) {
		System.out.println("SMS sent: " + message);
	}
}

class WhatsAppNotification implements Notification {
	public void send(String message) {
		System.out.println("WhatsApp sent: " + message);
	}
}

class NoficationFactory {

	public static Notification getInstance(String type) {
		return switch (type.toLowerCase()) {
		case "email" -> new EmailNotification();
		case "sms" -> new SmsNotification();
		case "whatspp" -> new WhatsAppNotification();
		default -> throw new RuntimeException("Unable to create object for an invalid notification type");
		};
	}
}

public class FactoryPattern_Notification {

	public static void main(String[] args) {
		Notification n;
		try {
			n = NoficationFactory.getInstance("email");
			n.send("Hello World: This is Email");

			n = NoficationFactory.getInstance("sms");
			n.send("Hello World: This is SMS");

			n = NoficationFactory.getInstance("whatspp");
			n.send("Hello World: This is Whatsapp message");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}




