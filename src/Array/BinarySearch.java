package Array;

import java.util.Scanner;

public class BinarySearch {
    static int binarySearch(int arr[], int key){
        int low = 0;
        int high = arr.length-1;
        while(low<= high){
           int mid = low + high /2;
            if(arr[mid] == key){
                return  mid;
            }else if(arr[mid] < key){
                low = mid + 1;
            }else{
                high = mid -1;
            }
        }
        return -1;

    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the size of the array");
        int n = input.nextInt();
        System.out.println("Entre the key of the element ");
        int key = input.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            System.out.println("Entre the element at index "+i);
            arr[i] = input.nextInt();
    }
    int result = binarySearch(arr, key);
    if(result == -1){
        System.out.println("Element not found");
    }else{
        System.out.println("Element found at index: "+result);
    }
    
}}
