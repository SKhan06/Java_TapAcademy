package Array;

import java.util.Scanner;

public class InsertionSort {
    static int[] insertionSort(int arr[],int n){
        for(int i=1;i<n; i++){
            int key = arr[i];
            int j = i-1;
            while( j>=0 && arr[j]>key){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
        return arr;
    }

              public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the size of the array");
        int n = input.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            System.out.println("Entre the element at index "+i);
            arr[i] = input.nextInt();
    }
    insertionSort(arr, n);
    System.out.println("sorted array is : ");
    for(int i = 0; i<n;i++){
        System.out.print(arr[i] + " ");
    }
    System.out.println();
    
}
        }
