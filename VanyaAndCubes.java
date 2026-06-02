import java.util.Scanner;

public class VanyaAndCubes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int sum = 0;
        int sum1 = 0;
        int r = 0;
        int count = 0;
        for(int i=1;;i++){
             sum=sum+i;
             sum1=sum1+sum;
             count=i;
            if(sum1==n){
                r=count;
                break;
            }
            if(sum1>n){
                r=count-1;
                break;
            }

        } 
        System.out.println(r); 
    }
}
