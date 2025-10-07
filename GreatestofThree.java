package If_Else;

import java.util.Scanner;

public class GreatestofThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number :");
        int x = sc.nextInt();
        System.out.print("Enter second number :");
        int y = sc.nextInt();
        System.out.print("Enter third number :");
        int z = sc.nextInt();

//        if(x>y && x>z){
//            System.out.println(x);
//        }else if(y>x && y>z){
//            System.out.println(y);
//        }else{
//            System.out.println(z);
//        }

                     //using nested if

        if(x>y){
            if(x>z){
                System.out.println(x);
            }else{
                System.out.println(z);
            }
        }else{
            if(y>z){
                System.out.println(y);
            }else{
                System.out.println(z);
            }
        }

    }
}

