package strings;
import java.util.Scanner;

public class Strings{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();

        
        String rev = "";
        for(int i = str.length()-1; i >= 0; i--) rev += str.charAt(i);
        System.out.println(str.equals(rev) ? "Palindrome" : "Not a palindrome");

        
        int vowels = 0;
        for(int i = 0; i < str.length(); i++){
            char c = Character.toLowerCase(str.charAt(i));
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') vowels++;
        }
        System.out.println("Number of vowels: " + vowels);

        
        int[] freq = new int[256];
        for(int i = 0; i < str.length(); i++) freq[str.charAt(i)]++;
        System.out.println("Character frequencies:");
        for(int i = 0; i < 256; i++){
            if(freq[i] != 0) System.out.println((char)i + ": " + freq[i]);
        }

        
        System.out.print("Enter another string to check anagram: ");
        String str2 = input.nextLine();
        if(str.replaceAll("\\s","").length() != str2.replaceAll("\\s","").length()){
            System.out.println("Not anagrams");
        } else {
            int[] count = new int[256];
            for(char c : str.toCharArray()) count[c]++;
            for(char c : str2.toCharArray()) count[c]--;
            boolean isAnagram = true;
            for(int i : count){
                if(i != 0){ isAnagram = false; break; }
            }
            System.out.println(isAnagram ? "Anagrams" : "Not anagrams");
        }

        // Longest word in sentence
        String[] words = str.split(" ");
        String longest = "";
        for(String word : words) if(word.length() > longest.length()) longest = word;
        System.out.println("Longest word: " + longest);
    }
}
