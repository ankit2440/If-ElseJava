package If_Else;

import java.util.Scanner;

public class SidesOfaTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first side of triangle :");
        int x = sc.nextInt();
        System.out.print("Enter second side of triangle :");
        int y = sc.nextInt();
        System.out.print("Enter third side of triangle :");
        int z = sc.nextInt();

        if(x+y>z && y+z>x && x+z>y){
            System.out.println("Yeah! these sides can be the sides of triangle");
        }else{
            System.out.println("No! these sides can't be the sides of triangle");
        }
    }
}
