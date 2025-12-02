package module5;

import java.util.*;

public class NameToInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter name: ");
            String name = sc.next();

            String first3 = name.substring(0, 3);
            int num = Integer.parseInt(first3);

            System.out.println("Converted number: " + num);
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Name must have at least 3 characters!");
        }
        catch (NumberFormatException e) {
            System.out.println("Error: First 3 characters must be digits!");
        }
    }
}
