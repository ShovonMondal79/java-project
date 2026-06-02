import java.util.Arrays;
import java.util.Scanner;

public class Pangram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        String s1 = input.next();
        String s2 = s1.toLowerCase();
        char[] arr = new char[n];
        String s3 = "";

        for(int i=0;i<n;i++){
            arr[i]=s2.charAt(i);
        }
        Arrays.sort(arr);
        for(int i=0;i<n-1;i++){
            if(arr[i]!=arr[i+1]){
                s3=s3+arr[i];//over write eliminate
            }
        }
        String s4 = s3+arr[n-1];//last character add
        String s5 = "abcdefghijklmnopqrstuvwxyz";

        if(s4.equals(s5)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        
    }
}
