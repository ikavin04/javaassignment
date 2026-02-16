package javaassignment.src;
public class CheckPalindrome {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 1};
        boolean palindrome = true;
        
        for (int i = 0; i < arr.length / 2; i++) {
            if (arr[i] != arr[arr.length - 1 - i]) {
                palindrome = false;
                break;
            }
        }
        
        System.out.println("Is palindrome: " + palindrome);
    }
}