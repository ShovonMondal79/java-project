import java.util.Scanner;
public class SimpleIfDemo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        int num = input.nextInt();

        if(num%5==0){
            System.out.println("Hi Five");
        }

        else if(num%2==0){
            System.out.println("Hi Even");
        }

        else{
            System.out.println("Worng number");
        }

    }
}
