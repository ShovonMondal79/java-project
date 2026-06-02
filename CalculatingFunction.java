import java.util.Scanner;

public class CalculatingFunction {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long n = input.nextLong();
        long r ;
    
        if(n%2==0){
            r=n/2;
        }
        else{
            r =(-n-1)/2;
        }

        System.out.println(r);
    }
}

