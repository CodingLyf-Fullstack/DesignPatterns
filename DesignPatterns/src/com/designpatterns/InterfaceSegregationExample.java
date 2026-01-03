package com.designpatterns;

/*
 *   Violation Example
 *   
 * interface Machine {
    void start();
    void stop();
    void print();   // Not needed by CoffeeMachine
}

class PrinterMachine implements Machine {
    public void start() { System.out.println("Printer started"); }
    public void stop()  { System.out.println("Printer stopped"); }
    public void print() { System.out.println("Printing document"); }
}

class CoffeeMachine implements Machine {
    public void start() { System.out.println("Coffee machine started"); }
    public void stop()  { System.out.println("Coffee machine stopped"); }
    public void print() { 
        throw new UnsupportedOperationException("Coffee machine cannot print");
    }
}*/

/**
 *  ISP Corrected example
 */
interface Startable {
    void start();
    void stop();
}

interface Printable {
    void print();
}

class PrinterMachine implements Startable, Printable {
    public void start() {
        System.out.println("Printer started");
    }

    public void stop() {
        System.out.println("Printer stopped");
    }

    public void print() {
        System.out.println("Printing document");
    }
}

class CoffeeMachine implements Startable {
    public void start() {
        System.out.println("Coffee machine started");
    }

    public void stop() {
        System.out.println("Coffee machine stopped");
    }
}