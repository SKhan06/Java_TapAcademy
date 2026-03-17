package Array;

import java.util.Scanner;

public class jaged2d {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        int[][] a = new int[2][];
        a[0] = new int[3];
        a[1] =  new int[5];
        for(int i =0 ; i<a.length;i++){
            for(int j = 0; j<a[i].length;j++){
                System.out.println("Entre the class " +i+" Student "+j);
                a[i][j]=input.nextInt();
            }
        }
        for(int i =0 ; i<a.length;i++){
            for(int j = 0; j<a[i].length;j++){
                System.out.println(a[i][j]);
            }
        }

    }
    
}
