package module2;

import java.util.*;

public class BitwiseOps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("AND = " + Integer.toBinaryString(a & b));
        System.out.println("OR  = " + Integer.toBinaryString(a | b));
        System.out.println("XOR = " + Integer.toBinaryString(a ^ b));
    }
}

