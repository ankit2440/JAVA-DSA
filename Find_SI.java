package Basics;

import java.util.Scanner;

public class Find_SI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principle :");
        double principle = sc.nextInt();
        System.out.print("Enter Rate :");
        double rate = sc.nextInt();
        System.out.print("Enter Time :");
        double time = sc.nextInt();

        double SI = (principle*rate*time)/100;
        System.out.print("Simple Interest is :");
        System.out.print(SI);
    };

}
