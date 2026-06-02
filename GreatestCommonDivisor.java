import java.util.Scanner;
public class GreatestCommonDivisor {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first integer number: ");
        int num1 = input.nextInt();
        System.out.print("Enter second integer number: ");
        int num2 = input.nextInt();
        for(int i=100; i>=2; i--){
            if(num1%i==0 && num2%i==0){
                System.out.println("The greatest common divisor: "+i);
                break;
            }
        }
    }
}
