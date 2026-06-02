import java.util.Scanner;

public class ClockConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s ="06:06";
        int a=0;
        int b = 0;
        int t=0;
        for(int i=0;i<2;i++){
            char c = s.charAt(i);
            a = (a*10)+(c-48);
        }
        for(int i=3;i<5;i++){
            char ch = s.charAt(i);
            b = (b*10)+(ch-48);
        }
        
        System.out.println(a);
        System.out.println(b);
        if(a>12){
           t=a-12;
            System.out.println(t+":"+b+" PM");
        }
        else if(a==0){
            t=12;
            System.out.println(t+":"+b+" AM");
        }
        else{
            t=a;
            System.out.println(t+":"+b+" AM");
        }

        

    }
    
}
