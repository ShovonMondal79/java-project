import java.util.Arrays;
import java.util.Scanner;

public class Increasing {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int t = input.nextInt();
       String[] arr1 = new String[t];
       for(int i=0;i<t;i++){
           int l = input.nextInt();
           int count=0;
           int[] arr = new int[l];

           for(int j=0;j<l;j++){
               arr[j]=input.nextInt();
           }
           Arrays.sort(arr);

           for(int j=0;j<l-1;j++){
               if(arr[j]==arr[j+1]){
                  count++;
               }   
           }

           if(count>0){
               arr1[i]="NO";
           }
           else{
               arr1[i]="YES";
           }

       }
       
       for(int i=0;i<t;i++){
           System.out.println(arr1[i]);
       }
        
    }
}
