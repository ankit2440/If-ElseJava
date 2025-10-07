package If_Else;

import java.util.Scanner;

public class Fout_digit_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        int x = sc.nextInt();
        if (x>999 && x<10000){                    // Here we use AND(&&) operator
            System.out.println("Is a 4 digit number");
        }else{
            System.out.println("Not a 4 dogit number");
        }
    }
}
