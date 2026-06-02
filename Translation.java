import java.util.Scanner;
public class Translation{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        String t = input.nextLine();
        String r = "" ;
        int x = t.length();
        for(int i =x-1; i>=0; i--){  
            r = r + t.charAt(i);
        }
        if(s.equals(r)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }   
    }
}