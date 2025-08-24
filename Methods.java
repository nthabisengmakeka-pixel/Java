package methods;
import java.util.Scanner;

public class Methods{

    static boolean isPrime(int n){
        if(n <= 1) return false;
        for(int i = 2; i <= n/2; i++) if(n % i == 0) return false;
        return true;
    }

    static int factorial(int n){
        int fact = 1;
        for(int i = 1; i <= n; i++) fact *= i;
        return fact;
    }

    static int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static String reverseString(String str){
        String rev = "";
        for(int i = str.length()-1; i >= 0; i--) rev += str.charAt(i);
        return rev;
    }

    static boolean isPalindrome(int n){
        int rev = 0, temp = n;
        while(temp != 0){
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }
        return n == rev;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number to check prime: ");
        int n = input.nextInt();
        System.out.println(isPrime(n) ? "Prime" : "Not prime");

        System.out.print("Enter number for factorial: ");
        n = input.nextInt();
        System.out.println("Factorial: " + factorial(n));

        System.out.print("Enter two numbers for GCD: ");
        int a = input.nextInt(), b = input.nextInt();
        System.out.println("GCD: " + gcd(a,b));

        input.nextLine(); // clear buffer
        System.out.print("Enter string to reverse: ");
        String str = input.nextLine();
        System.out.println("Reversed string: " + reverseString(str));

        System.out.print("Enter number to check palindrome: ");
        n = input.nextInt();
        System.out.println(isPalindrome(n) ? "Palindrome" : "Not palindrome");
    }
}

