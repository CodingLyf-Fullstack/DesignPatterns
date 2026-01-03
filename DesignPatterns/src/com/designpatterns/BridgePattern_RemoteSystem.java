package com.designpatterns;

/** Implementor */
interface Device {
	void turnOn();
	void turnOff();
}

/** Concrete Implementor */
class TV implements Device {
    public void turnOn() { System.out.println("TV turned ON"); }
    public void turnOff() { System.out.println("TV turned OFF"); }
}

class Radio implements Device {
    public void turnOn() { System.out.println("Radio turned ON"); }
    public void turnOff() { System.out.println("Radio turned OFF"); }
}

/** Abstraction */
abstract class Remote {
    protected Device device;

    public Remote(Device device) {
        this.device = device;
    }

    abstract void togglePower();
}
/** Refined Abstraction */
class BasicRemote extends Remote {
    public BasicRemote(Device device) { super(device); }

    void togglePower() {
        device.turnOn();
    }
}

class AdvancedRemote extends Remote {
    public AdvancedRemote(Device device) { super(device); }

    void togglePower() {
        device.turnOn();
        System.out.println("Advanced features enabled");
    }
}

public class BridgePattern_RemoteSystem {
    public static void main(String[] args) {
        Remote basicTVRemote = new BasicRemote(new TV());
        basicTVRemote.togglePower();

        Remote advancedRadioRemote = new AdvancedRemote(new Radio());
        advancedRadioRemote.togglePower();
    }
}




