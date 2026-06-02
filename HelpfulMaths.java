import java.util.Arrays;
import java.util.Scanner;

public class HelpfulMaths {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s1 = input.next();
        int len = s1.length();
         char[] c = new char[len];
         int a=len/2;
        for(int i=0;i<len;i++){
          c[i] = s1.charAt(i);
          //System.out.println(c);
        }
        Arrays.sort(c);
        for(int i=a;i<len;i++){
            System.out.print(c[i]);
            if(i!=len-1){
                System.out.print("+");
            }
            else{
                break;
            }
        }
    }
}
