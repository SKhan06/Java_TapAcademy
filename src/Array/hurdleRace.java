package Array;

import java.util.Scanner;

public class hurdleRace {
    static int hurdle(int k , int[] a){
        int max = 0;
        for(int i =0;i<a.length;i++){
            if(a[i]>max){
                max = a[i];
            }
            if(k >=max){
                return 0;
            }else{
                return max - k;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the number of hurdles");
        int n = input.nextInt();
        System.out.println("Entre the max height of the jump");
        int k = input.nextInt();
        int[] height = new int[n];
        for(int i = 0 ;i<n;i++){
            height[i]= input.nextInt();
        }
        System.out.println(hurdle(k, height));
    }
    
}
