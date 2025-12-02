package module4;

final class CentralBankRules {
    void showRules() {
        System.out.println("Central Bank Rules...");
    }
}

class Account {
    final String accountNumber = "12345678"; // cannot change

    final void bankPolicy() {  // cannot override
        System.out.println("Follow bank policy");
    }
}

class SavingsAccount extends Account { }
class CurrentAccount extends Account { }

public class BankMain {
    public static void main(String[] args) {
        Account a = new Account();
        System.out.println(a.accountNumber);
        a.bankPolicy();
    }
}
