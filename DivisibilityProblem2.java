import java.util.Scanner;
public class DivisibilityProblem2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr = new int[t];

        for(int i=0;i<t;i++){
            int x = input.nextInt();
            int y = input.nextInt();

            int r=x%y;
            if(r==0){
                arr[i]=0;
            }
            else{
                arr[i]=y-r;
            }
        }

        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }
    }
}
