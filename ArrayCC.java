import java.util.*;

public class ArrayCC {
    public static void update(int marks[]) {
        for(int i=0; i<marks.length; i++) {
            marks[i] = marks[i] + 1;
        }
    }
   

    public static int linearSearch(int numbers[], int key) {
        for(int i=0; i<numbers.length; i++) {
            if(numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static int largestNumber(int numbers[]) {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i<numbers.length; i++) {
            if(largest < numbers[i]) {
                largest = numbers[i];
            }
            if(smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        System.out.println("Smallest of numbers: " + smallest);
        return largest;
    }

    public static int binarySearch(int numbers[], int key) {
        int start = 0;
        int end = numbers.length - 1;
        while(start<=end) {
            int mid = (start+end)/2;
            if(numbers[mid] == key) {
                return mid;
            }
            else if(numbers[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        // int marks[] = {97, 98, 99};
        // update(marks);
        // for(int i=0; i<marks.length; i++) {
        //     System.out.println(marks[i] + " ");
        // }

        // int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16};
        // int key = 10;
        // int index = linearSearch(numbers, key);
        // if(index == -1) {
        //     System.out.println("Key not found!!");
        // } else {
        //     System.out.println("Key is found at index: " + index);
        // }

        // int numbers[] = {1, 2, 6, 3, 4};
        // System.out.println("Largest of numbers: " + largestNumber(numbers));

        int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16};
        int key = 10;
        System.out.println("Key is found at index: " + binarySearch(numbers, key));
    }

}

