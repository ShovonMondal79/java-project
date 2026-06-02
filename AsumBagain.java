import java.util.Scanner;
public class AsumBagain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int test_case = input.nextInt();
        int[] number = new int[test_case];
        
        for(int i=0;i<test_case;i++){
         int x = input.nextInt();
        int d=x/10;
        int r=x%10;
        number[i] = d+r;
        }

        for(int i=0;i<test_case;i++){
            System.out.println(number[i]);
        }
    }
}
