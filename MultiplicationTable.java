import java.util.Scanner;
public class MultiplicationTable {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int result;
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        for(int i=1; i<=10; i++){
            result = num*i;
            System.out.println(num+"*"+i+"="+result);
        }
    }
}
