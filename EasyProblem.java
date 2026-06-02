import java.util.Scanner;

public class EasyProblem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr = new int[t];
        for(int i=0;i<t;i++){
            int n = input.nextInt();
            arr[i] = n-1;            
        }
        for(int i=0;i<t;i++){           
            System.out.println(arr[i]);
        }
    }
}
