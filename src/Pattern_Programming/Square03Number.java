
package Pattern_Programming;

public class Square03Number{
    public static void main(String[] args) {
        int n = 5;
        int count = 1;
        for(int i = 0 ; i <n ; i++){
            for(int j =0 ; j <n; j++){
                System.out.print(count +j + " ");
            }
            count++;
            System.out.println();
        }
    }
}