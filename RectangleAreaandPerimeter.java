package If_Else;

import java.util.Scanner;

public class RectangleAreaandPerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length of Rectangle : ");
        int l= sc.nextInt();
        System.out.print("Enter Breadth of Rectangle ");
        int b= sc.nextInt();
        int Area = l*b;
        int Peri = 2*(l+b);
        if (Area > Peri){
            System.out.println("Area is greater");
        }else{
            System.out.println("Perimeter is greater");
        }
    }
}
