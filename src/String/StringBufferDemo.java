package String;

public class StringBufferDemo {
    public static void main(String[] args) {
    //    StringBuffer sb = new StringBuffer();
    //    System.out.println(sb.capacity());
    //      sb.append("Hello");
    //      sb.append(" World");
    //      sb.append(" Welcome to Javascript");
    //      System.out.println(sb);
    //         System.out.println(sb.capacity());
    //         sb.();
    //         System.out.println(sb.capacity());

            StringBuilder sb = new StringBuilder();
       System.out.println(sb.capacity());
         sb.append("Hello");
         sb.append(" World");
         sb.append(" Welcome to Javascript");
         System.out.println(sb);
            System.out.println(sb.capacity());
                sb.trimToSize();
                sb.delete(1,10 );
            System.out.println(sb);
            System.out.println(sb.capacity());




    }

    
    
}
