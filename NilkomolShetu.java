import java.util.Scanner;
public class NilkomolShetu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();
        int m = input.nextInt();
        int s1=0,s2=0,s3=0,s4=0;
        int[] c = new int[N];
        int[] b = new int[N];
        for(int i=0;i<N;i++){
            c[i]=input.nextInt();
        }
        for(int i=0;i<N;i++){
            b[i]=input.nextInt();
        }
        for(int i=0;i<=2*m-2;i=i+2){
            s1=s1+c[i];
        }
        for(int i=1;i<=2*m-1;i=i+2){
            s2=s2+c[i];
        }
        for(int i=0;i<=2*m-2;i+=2){
                s3=s3+b[i];
        }
        for(int i=1;i<=2*m-1;i=i+2){
            s4=s4+b[i];
        }
        if(s1==s2){
            if(s3>s4){
            System.out.print(s1);
            System.out.print(" "+s3);
            }
            else{
                System.out.print(s1);
                System.out.print(" "+s4);
            }
        }
        else if(s1>s2){
            System.out.print(s2);
            System.out.print(" "+s4);
        }
        else{
            System.out.print(s1);
            System.out.print(" "+s3);
        }
    }
}
