package com.designpatterns;

/** Problematic Code */
/*
 *
 *BankAccountService service = new RealBankAccountService();
  service.withdraw("ACC1001", 2000);
  service.withdraw("ACC1001", 2000); // repeated authentication
  service.deposit("ACC1001", 5000);
*/

/** Subject */
interface BankAccount {
void withdraw(String accNo, double amount);
void deposit(String accNo, double amount);
}
/** Real Subject */
class RealBankAccountService implements BankAccount {
    public void withdraw(String accNo, double amount) {
        System.out.println("Withdrawing " + amount + " from " + accNo);
    }
    public void deposit(String accNo, double amount) {
        System.out.println("Depositing " + amount + " into " + accNo);
    }
}

/** Proxy */
class BankAccountProxy implements BankAccount {
    private final RealBankAccountService service = new RealBankAccountService();

    public void withdraw(String accNo, double amount) {
        if (authenticate(accNo)) {
            System.out.println("Security check passed");
            service.withdraw(accNo, amount);
        } else {
            System.out.println("Access denied");
        }
    }

    public void deposit(String accNo, double amount) {
        if (authenticate(accNo)) {
            System.out.println("Security check passed");
            service.deposit(accNo, amount);
        } else {
            System.out.println("Access denied");
        }
    }

    private boolean authenticate(String accNo) {
        return accNo.startsWith("ACC"); // mock validation
    }
}


public class ProxyPattern_BankingApplication {
	public static void main(String[] args) {
        BankAccount account = new BankAccountProxy();
        account.withdraw("ACC1001", 2000);
        account.deposit("ACC1001", 5000);
    }
}
