import java.util.Scanner;
public class DrawASquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        String[] arr = new String[t];
        for(int j=0;j<t;j++){
            int l = input.nextInt();
            int r = input.nextInt();
            int d = input.nextInt();
            int u = input.nextInt();

            if(l==r && l==d && l==u){
                arr[j]="Yes";
            }
            else{
                arr[j]="No";
            }
        }

        for(int j=0;j<t;j++){
           System.out.println(arr[j]); 
        }

    }
}
