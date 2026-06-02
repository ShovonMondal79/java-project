import java.util.Arrays;
import java.util.Scanner;

public class PlusOneOntheSubset {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int [] arr1 = new int[t];
        for(int i=0;i<t;i++){

            int a = input.nextInt();
            int [] arr = new int[a];
            for(int j=0;j<a;j++){
                arr[j]=input.nextInt();
            }
            Arrays.sort(arr);
            int diff = (arr[a-1]-arr[0]);
            arr1[i]=diff;
        }

        for(int i=0;i<t;i++){
            System.out.println(arr1[i]);
        }
        
    }
}
