package BasicsOfJava;

import java.util.Scanner;

public class greatestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age of Ram:");
        int a = sc.nextInt();
        System.out.println("Enter age of Shyam:");
        int b = sc.nextInt();
        System.out.println("Enter age of Mohan");
        int c = sc.nextInt();

        if (a>b){
            if (a>c) System.out.println(a+" Ram is eldest");
            else System.out.println(c+" Mohan is eldest");
        }
        else {
            if (b>c) System.out.println(b+" Shyam is eldest");
            else System.out.println(c+" Mohan is eldest");
        }
    }
}
