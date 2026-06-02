import java.util.Scanner;

public class DominoPiling {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int M = input.nextInt();
        int N = input.nextInt();
        int mn = M*N;
        int div = mn/2;
        System.out.println(div);
    }
}
