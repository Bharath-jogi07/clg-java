package module5;

import java.util.*;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.next();

        try {
            if (!email.contains("@")) {
                throw new InvalidEmailException("Email must contain @ symbol!");
            }

            System.out.println("Valid Email!");
        }
        catch (InvalidEmailException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
