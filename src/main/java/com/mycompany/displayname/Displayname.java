package com.mycompany.displayname;

import java.util.Scanner;

public class Displayname {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        if (num1 < num2) {
            for (int i = num1; i <= num2; i++) {
                System.out.println(i);
            }
        } else if (num1 > num2) {
            for (int i = num1; i >= num2; i--) {
                System.out.println(i);
            }
        } else {
            System.out.println("Please enter different number");
        }

        input.close();
    }
}