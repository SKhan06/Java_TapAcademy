package Array;

import java.util.Scanner;

public class LinearSearch {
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
        for(int i = 0; i<n;i++){
            if(arr[i] == key){
                System.out.println("Element found at index " + i);
                return;
        }
        
    }
    System.out.println("Element not found in the array");
    
}
}
