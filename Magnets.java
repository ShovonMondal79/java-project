import java.util.Scanner;

public class Magnets {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t=input.nextInt();
        int[] arr = new int[t];
        int count = 1;

        for(int i=0;i<t;i++){
            arr[i] = input.nextInt();
        }
        
        for(int i=0;i<t-1;i++){                      
            if(arr[i]==arr[i+1]){
                count=count+0;
            }
            else{
                count++;
            }            
        }
        
        System.out.println(count);
        
    }
}
