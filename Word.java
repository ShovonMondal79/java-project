import java.util.Scanner;
public class Word {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s = input.nextLine();
        String u, l;
        int upper=0, lower=0;
        int len = s.length();     
        for(int i=0;i<len;i++){
            char c = s.charAt(i);
            if('A'<= c && c <='Z'){
                upper++;
            }
            else if('a'<=c && c<='z'){
                lower++;
            }
        }   
        if(lower==upper || lower>upper){
             u = s.toLowerCase();
            System.out.println(u);
        }
        else{
            l = s.toUpperCase();
            System.out.println(l);
        }
    }
}
