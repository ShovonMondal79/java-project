import java.util.Arrays;
import java.util.Scanner;
public class BoyOrGirl {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        int len = s.length();
        char[] c = new char[len];
        int count = 0;
        
        for(int i=0;i<len;i++){
            c[i] = s.charAt(i);
        }

        Arrays.sort(c);
       
        for(int i=0;i<len-1;i++){
             if(c[i]==c[i+1]){
                 count++;
             }
        }

        int r = len-count;

        if(r%2==0){
            System.out.println("CHAT WITH HER!");
        }
        else{
            System.out.println("IGNORE HIM!");
        }
    }
}
