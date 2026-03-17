package Pattern_Programming;

public class Assignment {

    public static void main(String[] args) {
        int n = 5;
        int Count = 1;
        for (int i = 1; i <= n; i++) {
            /*
        1 1 1 1 1
        1 2 1 1 1
        1 1 3 1 1
        1 1 1 4 1
        1 1 1 1 5
             */
            int count = 1;
            for (int j = 1; j <= n; j++) {
                if (i == j) {
                    System.out.print(i + " ");
                } else {
                    System.out.print(count + " ");
                }
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
             1 1 1 1 1
             1 2 1 1 1
             1 2 3 1 1
             1 2 3 4 1
             1 2 3 4 5
             */
            int count = 1;
            int one = 1;
            for (int j = 1; j <= n; j++) {
                if (j <= i) {
                    System.out.print(count + " ");
                    count++;
                } else {
                    System.out.print(one + " ");
                }
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
             1 1 1 1 1
             2 2 1 1 1
             3 3 3 1 1
             4 4 4 4 1
             5 5 5 5 5
             */
            int count = 1;

            for (int j = 1; j <= n; j++) {
                if (j <= i) {
                    System.out.print(i + " ");

                } else {
                    System.out.print(count + " ");
                }
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        int count1 = 5;
        for (int i = 1; i <= n; i++) {
            /*
            5 5 5 5 5
            4 4 4 4 4
            3 3 3 3 3
            2 2 2 2 2
            1 1 1 1 1          
             */

            for (int j = 1; j <= n; j++) {
                System.out.print(count1 + " ");
            }
            count1--;

            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
            5 4 3 2 1
            5 4 3 2 1
            5 4 3 2 1
            5 4 3 2 1
            5 4 3 2 1        
             */
            int count2 = 5;
            for (int j = 1; j <= n; j++) {
                System.out.print(count2-- + " ");
            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
            1 0 1 0 1 0
            0 1 0 1 0 1
            1 0 1 0 1 0
            0 1 0 1 0 1
            1 0 1 0 1 0        
             */
            if (i % 2 != 0) {
                System.out.print("1");
            } else if (i % 2 == 0) {
                System.out.print("0");
            }
            for (int j = 1; j <= n; j++) {
                if (((i + j) + 1) % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }

            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
            1 1 1 1 1
            0 1 1 1 1
            0 0 1 1 1
            0 0 0 1 1
            0 0 0 0 1         
             */
            for (int j = 1; j <= n; j++) {
                if (j < i) {
                    System.out.print(0 + " ");
                } else {
                    System.out.print(1 + " ");
                }
            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
            1 0 0 0 0 
            0 2 0 0 0
            0 0 3 0 0 
            0 0 0 4 0
            0 0 0 0 5         
             */

            for (int j = 1; j <= n; j++) {
                if (i == j) {
                    System.out.print(i + " ");
                } else {
                    System.out.print(0 + " ");
                }

            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
                 1
                1 2
               1 2 3  
              1 2 3 4
             1 2 3 4 5         
             */
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }
            int count = 1;

            for (int j = 1; j <= i; j++) {
                System.out.print(count++ + " ");
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
                  5
                4 5
              3 4 5  
            2 3 4 5
          1 2 3 4 5         
             */
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }
            int count = n - i + 1;

            for (int j = count; j <= n; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
                A B C D E
                B C D E
                C D E
                D E
                E  
       
             */
            int ch = 65 + (i + 1) - 2;

            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print((char) ch++ + " ");
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
                E D C B A
                E D C B
                E D C
                E D 
                E
             */
            int ch = 69;

            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print((char) ch-- + " ");
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        int ch = 65;
        for (int i = 1; i <= n; i++) {
            /*
                   A
                  B B
                 C C C
                D D D D
               E E E E E
             */
            for (int k = 0; k < n - i; k++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print((char) ch + " ");
            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        for (int i = 1; i <= n; i++) {
            /*
                   A
                 C B A 
               E D C B A
             G F E D C B A
           I H G F E D C B A
             */
            int chars = 65 + (i - 1) * 2;
            for (int k = 0; k < n - i; k++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print(" " + (char) chars--);
            }
            System.out.println();
        }
        System.out.println();

// -------------------------------------------------------***-------------------------------------------------------------
        int chs = 69;
        int chr = 66;
        int num = 9;
        for (int i = 1; i <= num; i++) {
            /*
                    E
                  D   D 
                C      C
               B        B
              A          A
               B        B
                C     C
                 D   D
                   E
             */
            if (i <= n) {
                for (int k = 0; k < n - i; k++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    if (j == 1 || j == i) {
                        System.out.print((char) chs + " ");
                    } else {
                        System.out.print("  ");
                    }
                }
                chs--;
                System.out.println();
            } else {
                int space = i - n;
                int count = num - i + 1;

                for (int k = 0; k < space; k++) {
                    System.out.print(" ");
                }

                for (int j = 1; j <= count; j++) {
                    if (j == 1 || j == count) {
                        System.out.print((char) chr + " ");
                    } else {
                        System.out.print("  ");
                    }
                }
                chr++;
                System.out.println();
            }
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------       
        for (int i = 1; i <= n; i++) {
            /*
                   E
                 D E
               C D E 
             B C D E
           A B C D E
             */
            int chars = 69 - i + 1;
            for (int k = 0; k < n - i; k++) {
                System.out.print("  ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print(" " + (char) chars++);
            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------
        int high = 0;
        int even;
        int odd;
        for (int i = 1; i <= n; i++) {
            /*
              1
              3 2
              4 5 6
              10 9 8 7
              11 12 13 14 15
             */
            even = high + i;
            odd = high + 1;  
            if(i %2 == 0){
                   high = even-1;
                for (int j = 1; j <= i; j++) {    
                    System.out.print(even-j + " ");
            }
            System.out.println();
            }
            else{
                for (int j = 1; j <= i; j++) {
                    System.out.print(odd++ + " ");
                    high = odd;

            }
            System.out.println();
            }
        
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------

         for (int i = 1; i <= n; i++) {
            /*
              E E E E E
              D D D D 
              C C C
              B B 
              A
             */
            int chars = 69 - i + 1;
            for (int j = 1; j <= n-i+1; j++) {
                System.out.print( (char) chars + " ");
            }
            System.out.println();
        }
        System.out.println();


         // -------------------------------------------------------***-------------------------------------------------------------

         for (int i = 1; i <= n; i++) {
            /*
              A B C D E 
              A B C D E 
              A B C D E 
              A B C D E 
              A B C D E 
             */
            int chars = 65;
            for (int j = 1; j <= n; j++) {
                System.out.print( (char) chars++ + " ");
            }
            System.out.println();
        }
        System.out.println();

        // -------------------------------------------------------***-------------------------------------------------------------

         for (int i = 1; i <= n; i++) {
            /*
              A B C D E 
                B C D E 
                  C D E 
                    D E 
                      E 
             */
            int chars = 65 + (i - 1)* 1 ;
            for(int k = 0 ; k< i - 1 ;k++){
                System.out.print("  ");

            }
            for (int j = 1; j <= n -i +1; j++) {
                System.out.print( (char) chars++ + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

}
