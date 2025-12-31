package BasicsOfJava;

import java.util.Scanner;

public class SumOfTwoNumberInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number : ");
        int a = sc.nextInt();
        System.out.println("Enter second number : ");
        int b = sc.nextInt();
        System.out.print("Sum of two numbers is : ");
        System.out.println(a+b);
    }
}
