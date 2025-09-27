/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        char operator = scanner.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Addition of two number is " + (num1 + num2) + ".0");
                break;
            case '-':
                System.out.println("Subtraction of two number is " + (num1 - num2) + ".0");
                break;
            case '*':
                System.out.println("Multiplication of two number is " + (num1 * num2) + ".0");
                break;
            case '/':
                if (num2 != 0) {
                    System.out.println("Division of two number is " + ((double) num1 / num2));
                } else {
                    System.out.println("Invalid Input");
                }
                break;
            case '%':
                if (num2 != 0) {
                    System.out.println("Modulo of two number is " + (num1 % num2) + ".0");
                } else {
                    System.out.println("Invalid Input");
                }
                break;
            default:
                System.out.println("Invalid Input");
                break;
        }

        scanner.close();
    }
}