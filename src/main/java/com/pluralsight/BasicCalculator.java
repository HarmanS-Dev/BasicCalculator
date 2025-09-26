package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int firstNum = input.nextInt();

        System.out.print("Enter the second number: ");
        int secondNum = input.nextInt();

        System.out.println("""
                Possible Calculations:
                    (A)dd
                    (S)ubtract
                    (M)ultiply
                    (D)ivide""");

        System.out.print("Please select an option: ");
        input.nextLine();
        String operation = input.nextLine();

        int result = firstNum * secondNum;
        System.out.printf("%d * %d = %d", firstNum, secondNum, result);

    }
}
