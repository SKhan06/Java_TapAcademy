package Array;

import java.util.Scanner;

public class BubbleSort {
    static int[] bubbleSort(int arr[],int n){
        for(int i=0;i<n-1; i++){
            for(int j =0; j<n-i -1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1] = temp;
                }
            }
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
    bubbleSort(arr, n);
    System.out.println("sorted array is : ");
    for(int i = 0; i<n;i++){
        System.out.print(arr[i] + " ");
    }
    System.out.println();
}
}