package com.designpatterns;

/** Product */
interface Phone {
    void getDescription();
}

/** Concrete Products */
class ApplePhone implements Phone {
    private String model;

    ApplePhone(String model) {
        this.model = model;
    }

    @Override
    public void getDescription() {
        System.out.println("Apple " + model);
    }
}

class SamsungPhone implements Phone {
    private String model;

    SamsungPhone(String model) {
        this.model = model;
    }

    @Override
    public void getDescription() {
        System.out.println("Samsung " + model);
    }
}

class OnePlusPhone implements Phone {
    private String model;

    OnePlusPhone(String model) {
        this.model = model;
    }

    @Override
    public void getDescription() {
        System.out.println("OnePlus " + model);
    }
}

//To avoid null pointer issues
class NullPhone implements Phone {
    @Override
    public void getDescription() {
        System.out.println("Invalid model");
    }
}

/** Abstract Factory */
interface PhoneFactory {
    Phone createPhoneInstance(String model);
}
/** Concrete Factories */
class AppleFactory implements PhoneFactory {
    @Override
    public Phone createPhoneInstance(String model) {
        switch (model) {
            case "iphone14": return new ApplePhone("iPhone 14");
            case "iphone14-pro": return new ApplePhone("iPhone 14 Pro");
            default: return new NullPhone();
        }
    }
}

class SamsungFactory implements PhoneFactory {
    @Override
    public Phone createPhoneInstance(String model) {
        switch (model) {
            case "s23": return new SamsungPhone("S23");
            case "s23-ultra": return new SamsungPhone("S23 Ultra");
            default: return new NullPhone();
        }
    }
}

class OnePlusFactory implements PhoneFactory {
    @Override
    public Phone createPhoneInstance(String model) {
        switch (model) {
            case "oneplus8": return new OnePlusPhone("OnePlus 8");
            case "oneplus9": return new OnePlusPhone("OnePlus 9");
            default: return new NullPhone();
        }
    }
}
/** Super Factory */
class PhoneStore {

    private PhoneStore() {}

    public static PhoneFactory getBrandFactory(String brand) {

        switch (brand) {
            case "Apple": return new AppleFactory();
            case "Samsung": return new SamsungFactory();
            case "OnePlus": return new OnePlusFactory();
            default: return null;
        }
    }
}


public class AbstractFactoryPattern_Phone {
    public static void main(String[] args) {

        PhoneFactory appleFactory = PhoneStore.getBrandFactory("Apple");
        Phone iphone14 = appleFactory.createPhoneInstance("iphone14");
        iphone14.getDescription();

        System.out.println();

        PhoneFactory samsungFactory = PhoneStore.getBrandFactory("Samsung");
        Phone s23 = samsungFactory.createPhoneInstance("s23");
        s23.getDescription();

        System.out.println();

        // invalid model handled safely
        Phone iphone10 = appleFactory.createPhoneInstance("iphone10");
        iphone10.getDescription();
    }
}

