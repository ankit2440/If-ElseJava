package If_Else;

import java.util.Scanner;

public class Divisible_by_5_or_3 {
//        public static void main(String[] args) {
//            Scanner sc = new Scanner(System.in);
//            System.out.print("Enter a number :");
//            int x = sc.nextInt();
//            if(x%3==0 || x%5==0){                  // Here we use OR(||) operator
//                System.out.println("Divisible by 5 or 3");
//            }else{
//                System.out.println("divisible by 5 or 3");
//            }
//
//
//        }



                                    //question solved here

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int x = sc.nextInt();
        if (x%3 == 0 && x%5 == 0){
            System.out.println("Number is divisible by 5 and 3 both");
        }else if (x%3 == 0){
            System.out.println("Number is divisible by 3");
        }else if (x%5 == 0){
            System.out.println("Number is divisible by 5");
        }else{
            System.out.println("Number is not divisible by 5 or 3");
        }
    }
}
