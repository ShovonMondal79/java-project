import java.util.Scanner;
public class SentinelValue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sum = 0;
        for(int i=1; i!=0; i++){
            System.out.print("Enter number: ");
            int num = input.nextInt();
            if(num==0){
                break;
            }
           sum = sum+num; 
        }
        System.out.println("Sum = "+sum);
    }
}

