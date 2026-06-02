import java.util.Scanner;

public class VanyaAndFence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int h = input.nextInt();
        int[] a = new int[n];
        int count = 0;
        for(int i=0;i<n;i++){
            a[i] = input.nextInt();
        }
        for(int i=0;i<n;i++){
            if(a[i]<=h){
                count++;
            }
            else{
                count=count+2;
            }
        }
        System.out.println(count);
    }
}
