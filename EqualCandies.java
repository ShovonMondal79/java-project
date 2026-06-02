import java.util.Arrays;
import java.util.Scanner;

public class EqualCandies {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr1 = new int[t];
        for(int i=0;i<t;i++){
           int n = input.nextInt();
           int sum = 0;
           int[] arr = new int[n];
           for(int j=0;j<n;j++){
               arr[j]=input.nextInt();
           }

           Arrays.sort(arr);
           int s=arr[0];
           
           for(int j=1;j<n;j++){
               sum = sum+(arr[j]-s);
           }
           arr1[i] = sum;
           
        }
       
        for(int i=0;i<t;i++){
           System.out.println(arr1[i]);
        }
       
    }
}
