import java.util.Scanner;

public class Hulk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();

        String before = "I hate ";
        String after = "I love ";
        String middle = "that ";
        String last = "it";

        for(int i=1;i<=n;i++){
            if(i%2!=0){
                System.out.print(before);
            }
            else{
                System.out.print(after);
            }

            if(i==n){
                System.out.print(last);
            }
            else{
                System.out.print(middle);
            }
        }

    }
}
