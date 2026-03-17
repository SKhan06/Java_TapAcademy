package Array;

import java.util.Scanner;

public class demo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[]a = new int[5];
        for(int i = 0; i<a.length; i++){
            System.out.println("Entre the age");
            a[i] = input.nextInt();

        }
    }
    
}
