package com.designpatterns;

/*
 *  Problematic code 
 * class Logger {
    void log(String msg) {
        System.out.println("LOG: " + msg);
    }
}

public class SingletonPattern {
    public static void main(String[] args) {
        Logger l1 = new Logger();
        Logger l2 = new Logger();
        l1.log("Start");
        l2.log("Processing");
    }
}*/

class Logger {

    private static Logger instance;

    private Logger() {
        // private constructor stops outside object creation
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String msg) {
        System.out.println("LOG: " + msg);
    }
}

public class SingletonPattern {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("App started");
        logger2.log("Request received");
    }
}




























