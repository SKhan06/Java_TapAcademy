package Programsondatatype;

import java.util.Scanner;

public class CircularArrayRotation {
    static int[] circularArrayRotation(int[] a , int k , int[] q){
        int[] res= new int[q.length];
        int[] b = new int[a.length];
        for(int i=0 ; i<a.length; i++){
            b[(i+k)%a.length] = a[i];
        }
        for(int i = 0; i<q.length;i++){
            res[i] =b[q[i]];
        }
        return res;

    }
        
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the number of elements");
        int n  = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Entre the number of rotation");
        int k = input.nextInt();
        System.out.println("Entre the number of queries");
        int m = input.nextInt();
        int[] queries = new int[m];
        for(int i = 0; i<n ; i++){
            arr[i] = input.nextInt();
        }
        for(int i = 0; i<m ; i++){
            queries[i] = input.nextInt();
        }
        int[] result = circularArrayRotation(arr, k, queries);
        for(int i = 0; i<result.length ; i++){
            System.out.println(result[i]);
        }
    }
    
}
