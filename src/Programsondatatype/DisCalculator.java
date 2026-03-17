package Programsondatatype;

import java.util.Scanner;

public class DisCalculator {
   static float discCalculator(float i, float s, float t,float n ){
        float d1 = 0.0f;
        float d2 = 0.0f;
          d1 = (i* (7/100f)) +( s* (3/100f)) + (t*( 2/100f)) +( n*( 1/100f));
          System.out.println(d1);
          float sum = i + s + t + n;
          if (sum <= 25000) {
            d2 = 0.0f;
          }else if(sum >=25001 && sum<= 50000){
            d2 = sum *(5/100f);
          }else if(sum>=50001 && sum <= 100000){
            d2 = sum *(7/100f);
          }else{
            d2 = sum * (10/100f);
          }
          System.out.println(d2);

          if(d1 > d2){
            return d1;
          }else{
            return d2;
          }    
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Entre the amount of iron");
        float i = input.nextFloat();
        System.out.println("Entre the amount of steel");
        float s = input.nextFloat();
        System.out.println("Entre the amount of tunsten");
        float t = input.nextFloat();
        System.out.println("Entre the amount of nickel");
        float n = input.nextFloat();
        float result =discCalculator(i,s,t,n);
        System.out.println(result);
        
    }
    
    
}
