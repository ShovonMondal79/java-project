import java.util.Scanner;

public class Bit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int x=0;
        String s;
        String x_in = "X++";
        String in_x = "++X";
        String x_de = "X--";
        String de_x = "--X";
        for(int i=0;i<t;i++){
            s = input.next();
            if(s.equals(x_in)){
                x++;
            }
            else if(s.equals(in_x)){
                ++x;
            }
            else if(s.equals(x_de)){
                x--; 
            }
            else{
                --x; 
            }   
        }

        System.out.println(x);
    }
}

