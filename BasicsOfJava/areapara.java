package BasicsOfJava;

import java.util.Scanner;

public class areapara {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter length:");
        int l = sc.nextInt();
        System.out.print("enter breadth:");
        int b = sc.nextInt();
        System.out.println("area");
        int a = l*b;
        System.out.println(a);
        System.out.println("parameter");
        int p = 2*(l+b);
        System.out.println(p);

        if (a>p) System.out.println("area is greater than parameter");
        if (p>a) System.out.println("parameter is  greater than area");
    }
}
