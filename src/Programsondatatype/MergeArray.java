package Programsondatatype;

import java.util.Scanner;

public class MergeArray {
    static  int[] mergeArrays(int[] arr1, int[] arr2){
        int[] res = new int[arr1.length + arr2.length];
        int i=0,j=0,k=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                res[k] = arr1[i];
                i++;
                k++;
            }else{
                res[k] = arr2[k];
                j++;
                k++;
            }
        }
         while(i<arr1.length){
            res[k] = arr1[i];
                i++;
                k++;
         }
            while(j<arr2.length){
                res[k] = arr2[j];
                    j++;
                    k++;
            }
        return res;
        
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the number of elements in first array");
        int n = input.nextInt();
        System.out.println("Entre the number of elements in second array");
        int m = input.nextInt();
        int[] arr1 = new int[n];
        int[] arr2 = new int[m];
        for(int i = 0;i<n ;i++){
            arr1[i] = input.nextInt();
        }
        for(int i = 0; i<m; i++){
            arr2[i] = input.nextInt();
        }
        int[] result = mergeArrays(arr1, arr2);
        System.out.println("Merged array:");
        for(int i =0;i<result.length;i++){
            System.out.println(result[i]);
        }
        
    }
    
}
