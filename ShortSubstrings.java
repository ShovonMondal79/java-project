import java.util.Scanner;

public class ShortSubstrings {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int x = 0;
        char[] arr = new char[t];
        for(int i=0;i<t;i++){

            String s = input.next();
            int len = s.length();
            x=len;
            int y = (len/2)+1;
            char[] c = new char[len];
            for(int j=0;j<len;j=j+2){
                c[j] = s.charAt(j);
                //System.out.print(c);
            }
            arr[i]=s.charAt(len-1);
            //System.out.print(s.charAt(len-1));
            
        }

        for(int i=0;i<t;i++){
            for(int j=0;j<x;j=j+2){
                System.out.print(c[j]);
            }
        
            System.out.println(arr[i]);
        }
       
    }
}
