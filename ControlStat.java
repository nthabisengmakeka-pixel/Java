package controlstat;
import java.util.Scanner;

public class ControlStat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Control Statements Menu ---");
            System.out.println("1. Check Even or Odd");
            System.out.println("2. Largest of three numbers (if-else)");
            System.out.println("3. Check Leap Year");
            System.out.println("4. Calculator (switch-case)");
            System.out.println("5. Check Vowel or Consonant");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int num = sc.nextInt();
                    if (num % 2 == 0)
                        System.out.println(num + " is Even");
                    else
                        System.out.println(num + " is Odd");
                    break;

                case 2:
                    System.out.print("Enter three numbers: ");
                    int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
                    if (a >= b && a >= c)
                        System.out.println("Largest is: " + a);
                    else if (b >= a && b >= c)
                        System.out.println("Largest is: " + b);
                    else
                        System.out.println("Largest is: " + c);
                    break;

                case 3:
                    System.out.print("Enter year: ");
                    int year = sc.nextInt();
                    if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))
                        System.out.println(year + " is Leap Year");
                    else
                        System.out.println(year + " is NOT Leap Year");
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    double x = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double y = sc.nextDouble();
                    System.out.print("Enter operator (+,-,*,/): ");
                    char op = sc.next().charAt(0);
                    switch (op) {
                        case '+': System.out.println("Result = " + (x+y)); break;
                        case '-': System.out.println("Result = " + (x-y)); break;
                        case '*': System.out.println("Result = " + (x*y)); break;
                        case '/': 
                            if (y != 0) System.out.println("Result = " + (x/y));
                            else System.out.println("Error: Divide by 0");
                            break;
                        default: System.out.println("Invalid operator!");
                    }
                    break;

                case 5:
                    System.out.print("Enter a character: ");
                    char ch = sc.next().toLowerCase().charAt(0);
                    if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                        System.out.println(ch + " is Vowel");
                    else if (ch >= 'a' && ch <= 'z')
                        System.out.println(ch + " is Consonant");
                    else
                        System.out.println("Not an alphabet");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
        
        
        
        
        
        
        final class A{
            final double PI;
            
            A(){
                this.PI = 3.142;
            }
            
            void method1(){
                final int num;
                num = 3;
                
            }
        }
    }
}



