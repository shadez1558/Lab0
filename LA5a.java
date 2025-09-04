// JUnit done broke :(

import java.util.Scanner;

public class LA5a {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the numerator for the first fraction: ");
        int numOne = scanner.nextInt();
        System.out.print("Enter the denominator for the first fraction: ");
        int denomOne = scanner.nextInt();
        System.out.print("Enter the numerator for the second fraction: ");
        int numTwo = scanner.nextInt();
        System.out.print("Enter the denominator for the second fraction: ");
        int denomTwo = scanner.nextInt();
        System.out.print("Enter the operation (+, -, *, /): ");
        String operation = scanner.next();

        int resultNum = 0;
        int resultDenom = 0;

        switch (operation) {
            case "+":
                resultNum = (numOne * denomTwo) + (numTwo * denomOne);
                resultDenom = denomOne * denomTwo;
                break;
            case "-":
                resultNum = (numOne * denomTwo) - (numTwo * denomOne);
                resultDenom = denomOne * denomTwo;
                break;
            case "*":
                resultNum = numOne * numTwo;
                resultDenom = denomOne * denomTwo;
                break;
            case "/":
                resultNum = numOne * denomTwo;
                resultDenom = denomOne * numTwo;
                break;
            default:
                System.out.println("Invalid operation.");
                scanner.close();
                return;
        }

        if (resultNum == 0) {
            System.out.println(numOne + "/" + denomOne + " " + operation + " " + numTwo + "/" + denomTwo + " = " + resultNum);
        } else {
            System.out.println(numOne + "/" + denomOne + " " + operation + " " + numTwo + "/" + denomTwo + " = " + resultNum + "/" + resultDenom);
        }
        
        scanner.close();
    }
}