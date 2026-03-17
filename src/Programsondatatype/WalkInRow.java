package Programsondatatype;

import java.util.Scanner;


public class WalkInRow {
    static int walkInRow(int[] a , int k){
        int width = 0;
        for(int i=0;i<a.length;i++){
            if(a[i]<=k){
                width =width +1;
            }else{
                width =width +2;

            }
        }
        return width;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the number of rows");
        int  n = input.nextInt();
        System.out.println("Entre the height of wall");
        int k = input.nextInt();
        int[] arr = new  int[n];
        for(int i=0;i<n ;i++){
            arr[i] = input.nextInt();
        }
        int result = walkInRow(arr, k);
        System.out.println("The width of the walk-in row is: " + result);
    }
    
}
