package BasicsOfJava;

import java.util.Scanner;

public class fiveDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a no.:");
        int n = sc.nextInt();

        if (9999<n && n<100000) System.out.println("Five digit no.");
        else System.out.println("Not a five digit no.");
    }
}
