package  arrays;
import java.util.Scanner;

public class Arrays{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = input.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter array elements: ");
        for(int i = 0; i < size; i++) arr[i] = input.nextInt();

        
        int largest = arr[0];
        for(int i = 1; i < size; i++) if(arr[i] > largest) largest = arr[i];
        System.out.println("Largest element: " + largest);

        
        for(int i = 0; i < size-1; i++){
            for(int j = i+1; j < size; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        for(int x : arr) System.out.print(x + " ");
        System.out.println();

        
        System.out.print("Enter element to search: ");
        int key = input.nextInt();
        boolean found = false;
        for(int i = 0; i < size; i++){
            if(arr[i] == key){ found = true; break; }
        }
        System.out.println(found ? "Element found" : "Element not found");

        
        System.out.print("Reversed array: ");
        for(int i = size-1; i >= 0; i--) System.out.print(arr[i] + " ");
        System.out.println();

        
        int secondLargest = Integer.MIN_VALUE;
        largest = Integer.MIN_VALUE;
        for(int x : arr){
            if(x > largest){
                secondLargest = largest;
                largest = x;
            } else if(x > secondLargest && x != largest){
                secondLargest = x;
            }
        }
        System.out.println("Second largest element: " + secondLargest);
    }
}

