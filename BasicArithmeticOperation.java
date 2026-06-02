import java.util.Scanner;
public class BasicArithmeticOperation{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Input first number: ");
        float x = input.nextFloat();
        System.out.print("Input second number: ");
        float y = input.nextFloat();

        float a= x+y;
        float b= x-y;
        float c= x*y;
        float d= x/y;
        float e= x%y;
        System.out.println(x+ "+" +y+ "=" +a);
        System.out.println(x+ "-" +y+ "=" +b);
        System.out.println(x+ "*" +y+ "=" +c);
        System.out.println(x+ "/" +y+ "="+d);
        System.out.println(x+ "%" +y+ "=" +e);
    }
}


