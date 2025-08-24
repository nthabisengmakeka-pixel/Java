package basics;

import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Basics & Syntax Menu ---");
            System.out.println("1. Print Hello, World!");
            System.out.println("2. Swap two numbers");
            System.out.println("3. Convert Celsius to Fahrenheit");
            System.out.println("4. Find the largest of three numbers");
            System.out.println("5. Print ASCII value of a character");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Hello, World!");
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    int a = sc.nextInt();
                    System.out.print("Enter second number: ");
                    int b = sc.nextInt();
                    a = a + b;
                    b = a - b;
                    a = a - b;
                    System.out.println("After swapping: a = " + a + ", b = " + b);
                    break;

                case 3:
                    System.out.print("Enter Celsius: ");
                    double c = sc.nextDouble();
                    double f = (c * 9/5) + 32;
                    System.out.println("Fahrenheit = " + f);
                    break;

                case 4:
                    System.out.print("Enter three numbers: ");
                    int n1 = sc.nextInt();
                    int n2 = sc.nextInt();
                    int n3 = sc.nextInt();
                    int largest = n1;
                    if (n2 > largest) largest = n2;
                    if (n3 > largest) largest = n3;
                    System.out.println("Largest is: " + largest);
                    break;

                case 5:
                    System.out.print("Enter a character: ");
                    char ch = sc.next().charAt(0);
                    System.out.println("ASCII value of " + ch + " = " + (int)ch);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}