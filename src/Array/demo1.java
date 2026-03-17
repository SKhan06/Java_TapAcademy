package Array;

import java.util.Scanner;

public class demo1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[][] a = new int[2][5];
        for(int i = 0; i<a.length;i++){
            for(int j = 0 ; j< a[i].length;j++){
                System.out.println("Entre the age " +i+"Student " +j);
                a[i][j] = input.nextInt();

}        }
  }

    
}
