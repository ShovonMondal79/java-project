import java.util.Scanner;

public class IQTest {
    public static void main(String[] args) {
        //code modifi kora lagbe
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        int even_count =0;
        int odd_count =0;
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                even_count++;
            }
            else{
                odd_count++;
            }
        }
        if(even_count > odd_count){
            System.out.println(even_count - odd_count);
        }
        if(even_count < odd_count){
            System.out.println(odd_count-even_count);
        }
    }
}
