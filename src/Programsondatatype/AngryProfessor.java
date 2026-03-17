package Programsondatatype;

import java.util.Scanner;

public class AngryProfessor {
    String angryProfessor(int k ,int[] a){
        int count = 0;
        for(int i= 0; i<a.length;i++){
            if(a[i]<=0){
                count++;
            }
            }
            if(count>=k){
                return "No"; // Return 1 to indicate "Yes"
            }else{
                return "Yes";
            }
        }
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("Entre the number of students");
            int n = input.nextInt();
            System.out.println("Entre the threshold number of students");
            int k = input.nextInt();
        int[] arrival =new int[n];
        for(int i =0 ; i<n;i++){
            arrival[i] = input.nextInt();
        }
        AngryProfessor ap = new AngryProfessor();
        System.out.println(ap.angryProfessor(k, arrival));
    

    }

    }
    
    

