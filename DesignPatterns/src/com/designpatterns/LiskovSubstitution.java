package com.designpatterns;

import java.util.ArrayList;
import java.util.List;

class Notification_LS {
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

class SendableNotification extends Notification_LS {
    public void send(String message) {
        System.out.println("Sending: " + message);
    }
}

class EmailNotification_LS extends SendableNotification {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SMSNotification_LS extends SendableNotification {
    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class PushNotification_LS extends Notification_LS {
    @Override
    public void log(String message) {
        System.out.println("Push logged only: " + message);
    }
}

class NotificationService {

    public void sendAll(List<Notification_LS> list) {

        for (Notification_LS n : list) {

            if (n instanceof SendableNotification) {
                ((SendableNotification) n).send("Hello!");
            } else {
                // Safe fallback for non-sendable notifications
                System.out.println("This type cannot send, logging instead");
                ((Notification_LS) n).log("Hello!");
            }
        }
    }
}


public class LiskovSubstitution {
	 public static void main(String[] args) {

	        List<Notification_LS> list = new ArrayList<>();
	        list.add(new EmailNotification_LS());
	        list.add(new SMSNotification_LS());
	        list.add(new PushNotification_LS());  // Works now

	        NotificationService service = new NotificationService();
	        service.sendAll(list);
	    }
}
