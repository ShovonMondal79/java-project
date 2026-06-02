import java.util.Scanner;
public class MinutesBeforeTheNewYear {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr = new int[t];
        for(int i=0;i<t;i++){
            int h = input.nextInt();
            int m = input.nextInt();
            arr[i]=((24-(h+1))*60)+(60-m);
        }    
        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }
    }
}
