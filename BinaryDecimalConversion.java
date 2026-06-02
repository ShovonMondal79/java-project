import java.util.Scanner;

public class BinaryDecimalConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*
        int a = input.nextInt();    //binary to desimal
        int temp = a;
        int j =0;
        double sum = 0;
        while(temp!=0){
            int r = temp%10;
            temp = temp/10;
            sum = sum+(r*(Math.pow(2,j))); 
            j++;
        }
        System.out.println((int)sum);
        */
    
    int a = input.nextInt();  //desimal to binary
    int j = 0;
    double sum=0;
    int temp = a;
    while(temp!=0){
        int r = temp%2;
        temp=temp/2;
       
        sum = sum+(r*(Math.pow(10,j)));
        j++;
         
    }
    System.out.println((int)sum);
    
    }
}
