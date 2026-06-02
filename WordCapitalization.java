import java.util.Scanner;
public class WordCapitalization {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        String t = "";
        int len = s.length();
        char[] arr = new char[len];

        for(int i=0;i<len;i++){
            arr[i] = s.charAt(i);
        }
        arr[0]=Character.toUpperCase(arr[0]);
        
        for(int i=0;i<len;i++){
            t=t+arr[i];
        }

        System.out.println(t);
    }
}
