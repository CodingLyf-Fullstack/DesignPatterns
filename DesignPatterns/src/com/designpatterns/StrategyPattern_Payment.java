package com.designpatterns;

/** Strategy */

interface PaymentStrategy {
    void pay(double amount);
}

/** Concrete Strategies*/
class CardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}

class UpiPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

/** Context */
class PaymentProcessor {
    private PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void process(double amount) {
        strategy.pay(amount);
    }
}


public class StrategyPattern_Payment {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor(new CardPayment());
        processor.process(1200);

        processor = new PaymentProcessor(new UpiPayment());
        processor.process(600);
    }
}

