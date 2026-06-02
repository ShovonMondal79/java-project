import java.util.Scanner;

public class Drinks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int sum = 0;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = input.nextInt();
        }
        for(int i=0;i<n;i++){
            //arr[i] = input.nextInt();
            sum = sum+arr[i];
        }
        double avg = (double)sum/(double)n;
        System.out.printf("%.12f",avg);
    }
}
