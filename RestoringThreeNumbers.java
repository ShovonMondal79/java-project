import java.util.Arrays;
import java.util.Scanner;

public class RestoringThreeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[4];

        for(int i=0;i<4;i++){
            arr[i]=input.nextInt();
        }

        Arrays.sort(arr);
        
        int big = arr[3];
        int small = arr[0];
        int second = arr[1];
        
        int c = big-small;
        int a = second-c;
        int b = small-a;
        
        System.out.print(a+" ");
        System.out.print(b+" ");
        System.out.print(c);
    }
}
