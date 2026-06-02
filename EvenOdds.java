import java.util.Scanner;
public class EvenOdds {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        int y = input.nextInt();
        int index = 0;
        int[] arr = new int[x];

        for(int i=1;i<=x;i+=2){
            arr[index]=i;
            index++;
        }

        for(int i=2;i<=x;i+=2){
            arr[index]=i;
            index++;
        }

        System.out.print(arr[y-1]);
    }
    
}
