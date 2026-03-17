package stringdemo;

public class demo {
    static int worldCount(String s){
        int count = 0;
        for(int i =0; i<s.length();i++){
            if(s.charAt(i) == 'o'){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String s = "How are you";
        System.out.println(worldCount(s));
        
    }
    
}
