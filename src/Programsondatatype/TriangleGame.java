package Programsondatatype;

import java.util.Scanner;

public class TriangleGame {
    static void triPrize(int a, int b, int c){
        if((a + b + c ) == 180){
            if(a==60 && b ==60 && c==60){
                System.out.println("Prize 2");
            }else if(a==90 || b==90 || c==90){
                System.out.println("Prize 3");
            }else{
                System.out.println("Prize 1");
            }
        }
        if((a + b + c) != 180){
            System.out.println("No Prize");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the first number");
        int a  =input.nextInt();
         System.out.println("Entre the second number");
        int b  =input.nextInt();
         System.out.println("Entre the third number");
        int c  =input.nextInt();
        triPrize(a, b, c);

        
    }
    
}
