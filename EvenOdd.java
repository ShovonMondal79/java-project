import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        long x = input.nextLong();
        long y = input.nextLong();
        long oddcount = (x+1)/2;

        if(y<=oddcount){
            System.out.println(2*y-1);
        }
        else{
            System.out.println(2*(y-oddcount));
        }
    }
}
