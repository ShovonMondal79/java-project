import java.util.Scanner;

public class StairPeakOrNeither {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
            int t = input.nextInt();
            String[] arr = new String[t];
            for(int i=0;i<t;i++){
                int a = input.nextInt();
                int b = input.nextInt();
                int c = input.nextInt();
                if(a<b && b<c){
                    arr[i]="STAIR";
                }
                else if(a<b && b>c){
                    arr[i]="PEAK";
                }
                else{
                    arr[i]="NONE";
                }
            }
            for(int i=0;i<t;i++){
                System.out.println(arr[i]);
            }
        
    }
}
