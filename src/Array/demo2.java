package Array;

import java.util.Scanner;

public class demo2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[][][] a = new int[2][3][5];
        for(int i = 0; i<a.length;i++){
            for(int j = 0 ; j< a[i].length;j++){
                for(int k = 0 ; k< a[i][j].length;k++){
                    System.out.println("Entre the age " +i+"Student " +j+" Subject "+k);
                    a[i][j][k] = input.nextInt();
                }
}        }
  }
}
