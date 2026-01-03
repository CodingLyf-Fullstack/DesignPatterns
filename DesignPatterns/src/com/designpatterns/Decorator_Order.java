package com.designpatterns;

/** Component */
interface Order {
	double cost();
}

/** Concrete Component */
class BasicOrder implements Order {
	public double cost() {
		return 500; // base price
	}
}

/** Decorator */
abstract class OrderDecorator implements Order {
	protected Order order;

	public OrderDecorator(Order order) {
		this.order = order;
	}
}

/** Concrete Decorators */
class GSTDecorator extends OrderDecorator {
	public GSTDecorator(Order order) {
		super(order);
	}

	public double cost() {
		return order.cost() + 50; // GST added
	}
}

class FastDeliveryDecorator extends OrderDecorator {
	public FastDeliveryDecorator(Order order) {
		super(order);
	}

	public double cost() {
		return order.cost() + 100; // delivery fee
	}
}

public class Decorator_Order {
	public static void main(String[] args) {
		Order order = new BasicOrder();
		order = new GSTDecorator(order);
		order = new FastDeliveryDecorator(order);

		System.out.println("Total Cost: " + order.cost());
	}
}





