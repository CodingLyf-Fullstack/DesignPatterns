package com.designpatterns;

import java.util.ArrayList;
import java.util.List;

/** Observer */
interface Observer {
	void update(String status);
}

/** Subject */
interface Subject {
	void addObserver(Observer observer);

	void notifyObservers(String message);
}

/** Concrete Observer */
class EmailService implements Observer {
	public void update(String status) {
		System.out.println("Email sent with status: " + status);
	}
}

class InventoryService implements Observer {
	public void update(String status) {
		System.out.println("Inventory updated for status: " + status);
	}
}

/** Concrete Subject */

class PaymentService implements Subject {
	private List<Observer> observers = new ArrayList<>();

	public void addObserver(Observer o) {
		observers.add(o);
	}

	public void notifyObservers(String status) {

		for (Observer o : observers) {
			o.update(status);
		}
	}

	public void makePayment() {
		System.out.println("Payment has been completed");
		notifyObservers("SUCCESS");
	}
}

public class ObserverDemo {
	public static void main(String[] args) {
		PaymentService payment = new PaymentService();

		payment.addObserver(new EmailService());
		payment.addObserver(new InventoryService());

		payment.makePayment();
	}
}




