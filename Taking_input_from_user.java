package Basics;

import java.util.Scanner;

public class Taking_input_from_user{
    public static void main(String[] args) {

//        Scanner sc = new Scanner(System.in);
//        double r = sc.nextDouble();
//        double Area = 3.14 * r * r;
//        System.out.println(Area);


                                               //oR

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Radius:");
        double r = sc.nextDouble();
        double Area= 3.14*r*r;
        System.out.print("Area is: " );
        System.out.println(Area);


    }
}
