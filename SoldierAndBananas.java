import java.util.Scanner;
public class SoldierAndBananas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int k = input.nextInt();
        int n = input.nextInt();
        int w = input.nextInt();
        int s=0,r;
        if(w==0){
            System.out.println(w);
        }
        else{
            for(int i=1; i<=w; i++){
                s=s+(k*i);
            }
            if(s<n){
                System.out.println("0");
            }
            else{
                r=s-n;
                System.out.println(r);
            }
        }
    }
}