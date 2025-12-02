package module4;
interface Bank {
    int rateOfInterest();
}

class SBI implements Bank {
    public int rateOfInterest() {
        return 6;
    }
}

class HDFC implements Bank {
    public int rateOfInterest() {
        return 8;
    }
}

public class BankMain2 {
    public static void main(String[] args) {
        Bank b = new SBI();
        System.out.println(b.rateOfInterest());

        b = new HDFC();
        System.out.println(b.rateOfInterest());
    }
}
