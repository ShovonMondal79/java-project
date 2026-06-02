import java.util.Scanner;
public class BeautifulYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        for(int i=x;;i++){
            x++;
            int a=(x/1000);
            int b=(x/100)%10;
            int c=(x/10)%10;
            int d=(x%10);
        if(a!=b && a!=c && a!=d && b!=c && b!=d && c!=d){
            System.out.println(x);
            break;
        }
        }
    }
}