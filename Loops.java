package loops;
import java.util.Scanner;

public class Loops{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter a number for factorial: ");
        int n = input.nextInt();
        int factorial = 1;
        for(int i = 1; i <= n; i++) factorial *= i;
        System.out.println("Factorial: " + factorial);

        
        System.out.print("Enter number of Fibonacci terms: ");
        int terms = input.nextInt();
        int a = 0, b = 1;
        System.out.print("Fibonacci: " + a + " " + b + " ");
        for(int i = 3; i <= terms; i++){
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();

        
        System.out.print("Enter number to reverse: ");
        int num = input.nextInt();
        int rev = 0;
        int temp = num;
        while(temp != 0){
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        System.out.println("Reversed number: " + rev);

        
        temp = num;
        int sum = 0;
        while(temp != 0){
            sum += temp % 10;
            temp /= 10;
        }
        System.out.println("Sum of digits: " + sum);


        System.out.print("Prime numbers from 1 to 100: ");
        for(int i = 2; i <= 100; i++){
            boolean isPrime = true;
            for(int j = 2; j <= i/2; j++){
                if(i % j == 0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime) System.out.print(i + " ");
        }
        System.out.println();
    }
}

