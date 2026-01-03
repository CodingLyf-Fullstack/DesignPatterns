package com.designpatterns;

/** Subsystems */ 

class AccountValidator {
    void validate(String acc) { System.out.println("Account validated"); }
}

class BalanceChecker {
    void check(String acc, double amt) { System.out.println("Balance checked"); }
}

class TransferService {
    void transfer(String from, String to, double amt) {
        System.out.println("Amount transferred");
    }
}

class NotifyService {
    void notifyUser(String acc) { System.out.println("Notification sent"); }
}

/** Facade */ 
class BankFacade {
    private final AccountValidator validator = new AccountValidator();
    private final BalanceChecker checker = new BalanceChecker();
    private final TransferService transfer = new TransferService();
    private final NotifyService notify = new NotifyService();

void transferMoney(String from, String to, double amt) {
    validator.validate(from);
    checker.check(from, amt);
    transfer.transfer(from, to, amt);
    notify.notifyUser(from);
}
}

   
public class FacadePattern_BankingApp {
    public static void main(String[] args) {
        BankFacade facade = new BankFacade();
        facade.transferMoney("ACC101", "ACC202", 5000);
    }
}

