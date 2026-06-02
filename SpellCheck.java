import java.util.Scanner;
import java.util.Arrays;

public class SpellCheck {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        String[] st = new String[t];

        for(int i=0;i<t;i++){
            int len = input.nextInt();
            String s = input.next();
            String p = "";//sorted store
            String q = "Timru";
                //string s convert to character array
            char[] arr = new char[len];
            for(int j=0;j<len;j++){
                char c = s.charAt(j);  
                arr[j] = c;
            }
            Arrays.sort(arr);
            //sorted array convert to String p
            for(int j=0;j<len;j++){
            
                p=p+arr[j];   
            }
        
            if(p.equals(q)){
                st[i]="YES";
            }
            else{
                st[i]="NO";
            }
        }
        for(int i=0;i<t;i++){
            System.out.println(st[i]);
        }
        
    }
}
