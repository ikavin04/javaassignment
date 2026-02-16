package javaassignment.src;

public class FindLargestSmallest {
    public static void main(String[] args) {
        int[] arr = {12, 3, 45, 7, 9, 1};
        int largest = arr[0];
        int smallest = arr[0];
        
        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
            if (num < smallest) {
                smallest = num;
            }
        }
        
        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);
    }
}