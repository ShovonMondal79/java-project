import java.util.Scanner;

public class VasyaTheHipster {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int big,small;
        if(a>b){
            big=a;
            small=b;
        }
        else{
            big=b;
            small=a;
        }
        System.out.print(small+" ");
        System.out.print((big-small)/2);
    }
}
