package If_Else;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        //use case 1
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a number :");
//        int x = sc.nextInt();
//        System.out.println((x%2==0) ? "Even" : "Odd");

        //Use case 2

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number :");
        int x = sc.nextInt();
        System.out.print("Enter second number :");
        int y = sc.nextInt();
        System.out.print("Enter third number :");
        int z = sc.nextInt();
        System.out.println((x>y)? ((x>z)?x:z) : ((y>z)?y:z));    //(x>y)? ((x>z)?x:z) : ((y>z)?y:z);
    }
}
