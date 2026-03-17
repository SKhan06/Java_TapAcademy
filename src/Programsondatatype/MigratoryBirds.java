package Programsondatatype;

import java.util.Scanner;

public class MigratoryBirds {
    static int migratoryBirds(int[] a){
        int[] birds = new int[a.length];
        for(int i =0; i<a.length;i++){
            birds[a[i]]++;
        }
        int max =-1; 
        int maxIndex = 0;
        for(int i = 1 ; i<birds.length;i++){
            if(birds[i]>max){
                max = birds[i];
                maxIndex= i;
            }
        }
        return maxIndex;
        
    }
        

    public static void main(String[] args) {
        Scanner input = new Scanner((System.in));
        System.out.println("Entre the number of bird");
        int n = input.nextInt();
        int[] a = new int[n];
        for(int i = 0; i<n;i++){
            a[i] = input.nextInt();
        }
        System.out.println(migratoryBirds(a));
        
    }
    
}
