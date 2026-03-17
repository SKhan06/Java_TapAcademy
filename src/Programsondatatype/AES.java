package Programsondatatype;

import java.util.Scanner;

public class AES {
    static  boolean  aes(int n){
        int count = 0;
        for(int i = 1;i<=n; i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            return true;
        }else{
            return false;
        }
        
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the number of elements");
        int n = input.nextInt();
        System.out.println(aes(n));
        
    }
    
}
