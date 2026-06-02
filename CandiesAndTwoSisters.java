import java.util.Scanner;

public class CandiesAndTwoSisters {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr = new int[t];

        for(int i=0;i<t;i++){
            int n = input.nextInt();
            int a = 0;

            if(n%2==0){
                arr[i] = (n/2)-1;
            }
            else{
                arr[i] = n/2;
            }
            
        }

        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }

    }
}
