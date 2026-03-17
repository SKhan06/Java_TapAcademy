package Array;

import java.util.Scanner;

public class jaged3d {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][][] a = new int[2][][];
        a[0] =new int[3][];
        a[1]= new int[2][];
        a[0][0]=new int[2];
        a[0][1]=new int[3];
        a[0][2]=new int[3];
        a[1][0]=new int[1];
        a[1][1]= new int[3];
        for(int i = 0; i< a.length;i++){
            for(int j = 0; j<a[i].length;j++){
                for(int k = 0;k<a[i][j].length;k++){
                    System.out.println("Entre the school "+i+ " class "+j+" student "+k);
                    a[i][j][k] = input.nextInt();
                }
            }
        }

        for(int i = 0; i< a.length;i++){
            for(int j = 0; j<a[i].length;j++){
                for(int k = 0;k<a[j].length;k++){
                    System.out.println(a[i][j][k]);
                                   }
            }
        }
    }
    
}
