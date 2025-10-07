package If_Else;

import java.util.Scanner;

public class Profit_OR_Loss {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the cost price :");
        double cp = sc.nextDouble();
        System.out.print("Enter the selling price :");
        double sp = sc.nextDouble();
        if (cp>sp){
            System.out.print("Loss of :"+(cp-sp));
        } else if (cp<sp) {
            System.out.print("Profi of :"+(sp-cp));
        }else{
            System.out.println("No loss No profit");
        }
    }
}
