import java.util.Scanner;

public class Marathon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int[] arr = new int[t];

        for(int i=0;i<t;i++){
            int a = input.nextInt();
            int b = input.nextInt();
            int c = input.nextInt();
            int d = input.nextInt();
            int count = 0;

            if(a<b){
            
                count++;
            }
            if(a<c){
            
               count++;
            }
            if(a<d){
            
                count++;
            }
            arr[i]=count;
            
        }
        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }
    }
}
