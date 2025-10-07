package If_Else;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Check_no_is_integer_or_not {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        double x = sc.nextDouble();
        int n = (int)x;
        if(x-n == 0){
            System.out.println("Is an integer");
        }
        else{
            System.out.println("Not an integer");
        }

                    // OR

//        if(x == (int)x){
//            System.out.println("IS an integer");
//        }
//        else{
//            System.out.println("Not an integer");
//        }


    }
}
