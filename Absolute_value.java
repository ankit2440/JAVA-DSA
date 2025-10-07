package If_Else;

import java.util.Scanner;

public class Absolute_value {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number :");
        int x = sc.nextInt();
//        if( x >= 0){
//            System.out.print("Absolute value of number is :");
//            System.out.println(x);
//        }
//        else{
//            System.out.print("Absolute value of number is :");
//            System.out.println(-x);
//        }

                   //OR

        if(x<0) {
            x = -x;
        }
        System.out.println(x);

    }
}
