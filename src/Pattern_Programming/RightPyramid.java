package Pattern_Programming;

public class RightPyramid {
    public static void main(String[] args) {

        for(int i = 1 ; i<=5 ;i++){ 
            
            /*     * * * * *
                   * * * *
                   * * *
                   * *
                   *      */
            for(int j = 5 ; j>=i;j--){   
                System.out.print(" *");
            }
            System.out.println();   
        }
        System.out.println();



        int n = 5;

         /*           *
                     **
                    ***
                   ****
                  *****  */
         for(int i = 0 ; i<n ;i++){
           for(int k = 0;  k <= (n-1)-i;k++ ){
            System.out.print(" ");
           }
            for(int j = 0 ; j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();


        for(int i = 0 ; i<n ; i++){

            /*          *
                       * *
                      * * *
                     * * * *
             */
            for(int k =0; k<(n-1)-i;k++){
                System.out.print(" ");
            }
            for(int j = 0 ; j<=i; j++){           
                System.out.print("* ");
                }
                System.out.println();
            }
            System.out.println();
            


        for(int i = 0 ; i<n ; i++){

            /*          *
                       * *
                      *   *
                     *     *
                    *  *  * *
             */
            for(int k =0; k<(n-1)-i;k++){
                System.out.print(" ");
            }
            for(int j = 0 ; j<=i; j++){
                if(j == 0 || j==i || i == n-1 ){
                    System.out.print("* ");

                }else{
                    System.out.print("  ");
                }
                
            }
            System.out.println();
        }
        System.out.println();


        for(int i = 0 ; i<n ; i++){

            /*          1
                       1 2
                      1   3
                     1     4
                    1 2 3 4 5
             */
            for(int k =0; k<(n-1)-i;k++){
                System.out.print(" ");
            }
            for(int j = 0 ; j<=i; j++){
                if(j == 0  ){
                    System.out.print("1 ");

                }else if(j==i || i == n-1  ){
                    System.out.print(j +1 + " ");
                }
                else{
                    System.out.print("  ");
                }
                
            }
            System.out.println();

        }
        System.out.println();





        for(int i = 0 ; i<n ; i++){

            /*          1
                        1 2
                        1   3
                        1     4
                        1 2 3 4 5
             */
            
            for(int j = 0 ; j<=i; j++){
                if(j == 0  ){
                    System.out.print("1 ");

                }else if(j==i || i == n-1  ){
                    System.out.print(j +1 + " ");
                }
                else{
                    System.out.print("  ");
                }
                
            }
            System.out.println();

        }
        System.out.println();



          for(int i = 0 ; i<n ; i++){

            /*          1
                        1 2
                        1 2  3
                        1 2  3  4
                        1 2  3  4 5
             */
            
            for(int j = 0 ; j<=i; j++){  
             System.out.print(j +1 + " ");   
            }
            System.out.println();

        }
        System.out.println();



        for(int i = 1 ; i<=n ; i++){
            /*          1 2 3 4 5
                        2     5
                        3   5
                        4 5
                        5
             */  
            int count = i;
            for(int j = 1 ; j<=(n -i)+1; j++){  
                if( j ==1 || i ==1 || j == (n-i)+1 ){
                    System.out.print(count++ + " "); 
                }else{
                    System.out.print("  ");
                }       
            }
            System.out.println();
        }
        System.out.println();


        for(int i = 1 ; i<=n ; i++){
            /*          *
                        * * *     
                        * * * * *   
                        * * * * * * *
                        * * * * * * * * *
             */
           for(int j = 1 ; j  <= (2*i)-1 ; j++){
            System.out.print("* ");
           }
            System.out.println();
        }
        System.out.println();


         for(int i = 1 ; i<=n ; i++){
            /*          *
                      * * *      
                    * * * * *   
                  * * * * * * *
                * * * * * * * * *
             */
            for(int k =1; k <= (n-i)  ; k++){
                System.out.print(" ");
            }
            
           for(int j = 1 ; j  <= (2*i)-1 ; j++){
            System.out.print("*");
           }
            System.out.println();
        }
        System.out.println();


        
         for(int i = 1 ; i<=n ; i++){
            /*          1
                        1 2 1      
                        1 2 3 2 1  
                        1 2 3 4 3 2 1 
                        1 2 3 4 5 4 3 2 1
             */  
            int count = 1; 
           for(int j = 1 ; j  <= (2*i)-1 ; j++){
            if(j <i){
                System.out.print(count++ + " ");
            }else{
                System.out.print(count-- + " ");
            }
           }
            System.out.println();
        }
        System.out.println();


        for(int i = 1 ; i<=n ; i++){
            /*            1
                        1 2 1      
                      1 2 3 2 1   
                    1 2 3 4 3 2 1 
                  1 2 3 4 5 4 3 2 1
             */  
            for(int k = 0; k < n-i; k++){
                System.out.print(" ");
            } 
            int count = 1; 
           for(int j = 1 ; j  <= (2*i)-1 ; j++){
            if(j <i){
                System.out.print(count++);
            }else{
                System.out.print(count--);
            }
           }
            System.out.println();
        }
        System.out.println();


         for(int i = 1 ; i<=n ; i++){
            /*      1 1 1 1 1 2   
                    3 2 2 2 2 2         
                    3 3 3 3 3 4     
                    5 4 4 4 4 4  
                    5 5 5 5 5 6 
             */   
            if(i % 2 == 0){
                System.out.print(i + 1 );
            }
           for(int j = 1 ; j <=n ; j++){
            System.out.print(i);
            }
            if(i %2 !=0){
                System.out.print(i+1);
            }
           
            System.out.println();
        }
        System.out.println(); 


        
         for(int i = 1 ; i<=n ; i++){
            /*            *
                        * * 
                      * * *    
                    * * * *   
                  * * * * *  
             */   
            for(int k = 0 ; k < n-i; k++){
                System.out.print(" ");
            }
        
            
           for(int j = 1 ; j <=i ; j++){
            System.out.print("*");
            }
            System.out.println();
        }


        for(int i = 1 ; i<=n ; i++){
            /*      1
                    2 2
                    3 3 3  
                    4 4 4 4
                    5 5 5 5 5
                    4 4 4 4
                    3 3 3
                    2 2
                    1
                  
             */   
           for(int j = 1 ; j <=i ; j++){
            System.out.print(i + " ");
           }
            System.out.println();
        }
        for(int i = n-1; i>=1;i--){
            for(int j = 1; j<=i ;j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
        System.out.println();



        int count = 1;
        for(int i = 1 ; i<=n ; i++){
            /*      1
                    2  3
                    4  5  6  
                    7  8  9  10
                    11 12 13 14 15
             */  
           for(int j = 1 ; j <=i ; j++){
            System.out.print(count++ + " ");
           }
            System.out.println();
        }
        System.out.println();


         for(int i = 1 ; i<=n ; i++){
            /*      1
                    3  *  2   
                    6  *  5  *  4 
                    10 *  9  *  8  *  7 
                    15 *  14 *  13 * 12 * 11
             */  
            int count1 = (i*(i+1))/2;
           for(int j = 1 ; j <=i ; j++){
            System.out.print(count1-j+1 + " ");
            if(j != i){
                System.out.print("* ");
            }
           }
            System.out.println();
        }

         for(int i = 1 ; i<=n ; i++){
            /*      A
                    B B  
                    C C C
                    D D D D
                    E E E E E 
             */  
            char ch = (char) (65 +i -1);// First Method
           // char ch = 'A'; // Second Method
          // int ch = 65 ;//Third Method
           for(int j = 1 ; j <=i ; j++){
           System.out.print(ch + " ");
           //System.out.println((char)ch + " ");for third method
           }
           //ch++;//for Second Method
            System.out.println();
        }
            

        for(int i = 1 ; i<=n ; i++){
            /*      A
                    A B  
                    A B C
                    A B C D
                    A B C D E 
             */  
           char ch = 'A' ;
           for(int j = 1 ; j <=i ; j++){
           System.out.print(ch++ + " ");
           }
           
            System.out.println();
        }
        

         char ch = 'A' ;
        for(int i = 1 ; i<=n ; i++){
            /*      A
                    B C  
                    D E F
                    G H I J
                    K L M N O 
             */  
          
           for(int j = 1 ; j <=i ; j++){
           System.out.print(ch++ + " ");
           }
           
            System.out.println();
        }
        
        }
           
    }

    

