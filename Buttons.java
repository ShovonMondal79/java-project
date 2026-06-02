import java.util.Scanner;

public class Buttons {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //wrong answer
        int t = input.nextInt();
        String[] arr = new String[t];
        for(int i=0;i<t;i++){
            int a = input.nextInt();
            int b = input.nextInt();
            int c = input.nextInt();
            int sum = a+b+c;
            if(sum%2!=0){
                arr[i]="First";
            }
            else{
                arr[i]="Second";
            }
        }
        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }
    }
}
