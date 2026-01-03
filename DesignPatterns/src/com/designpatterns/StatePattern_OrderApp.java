package com.designpatterns;

/** State interface */
interface OrderState {
	void next(OrderContext ctx);

	void printStatus();
}

/** Context */
class OrderContext {
	private OrderState state;

	public OrderContext(OrderState state) {
		this.state = state;
	}

	public void setState(OrderState state) {
		this.state = state;
	}

	public void nextState() {
		state.next(this);
	}

	public void printStatus() {
		state.printStatus();
	}
}

/** Concrete States */
class NewState implements OrderState {
	
	public void next(OrderContext ctx) {
		ctx.setState(new PackedState());
	}

	public void printStatus() {
		System.out.println("Order placed, waiting for packing.");
	}
}

class PackedState implements OrderState {
	
	public void next(OrderContext ctx) {
		ctx.setState(new ShippedState());
	}

	public void printStatus() {
		System.out.println("Order packed and ready for shipment.");
	}
}

class ShippedState implements OrderState {
	public void next(OrderContext ctx) {
		ctx.setState(new DeliveredState());
	}


	public void printStatus() {
		System.out.println("Order shipped.");
	}
}

class DeliveredState implements OrderState {
	public void next(OrderContext ctx) {
		System.out.println("Order already delivered.");
	}

	public void printStatus() {
		System.out.println("Order delivered to customer.");
	}
}

/** Usage */
public class StatePattern_OrderApp {
	public static void main(String[] args) {
		OrderContext order = new OrderContext(new NewState());
		order.printStatus();

		order.nextState();
		order.printStatus();

		order.nextState();
		order.printStatus();
	}
}
