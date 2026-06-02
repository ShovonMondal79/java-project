import java.util.Scanner;
public class AplusB {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr = new int[t];
        for(int i=0;i<t;i++){
            String s = input.next();
            int A = s.charAt(0);//A store ascii value
            int B = s.charAt(2);//B store ascii value
            arr[i] = (A-48)+(B-48);
        }
        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }
    }
}