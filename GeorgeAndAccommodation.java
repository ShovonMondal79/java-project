import java.util.Scanner;

public class GeorgeAndAccommodation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i = input.nextInt();
        int count = 0;
        for(int j=1;j<=i;j++){
            int x = input.nextInt();
            int y = input.nextInt();
            if((x+2)<=y){
                count++;
            }
        }
        System.out.println(count);
    }
}
