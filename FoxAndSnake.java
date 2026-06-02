import java.util.Scanner;
public class FoxAndSnake {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        int y = input.nextInt();
        for(int row=0;row<x;row++){
            if(row%2==0){
                for(int col=0;col<y;col++){
                System.out.print("#");
                }
            System.out.println();
            }

            else{
                if((row/2)%2==0){
                    for(int col=0;col<y-1;col++){
                    System.out.print(".");
                    }
                    System.out.print("#");
                    System.out.println();
                }
                else{
                    System.out.print("#");
                    for(int col=0;col<y-1;col++){
                    System.out.print(".");
                    }
                    System.out.println();
                }
            }
            
        }
    }
}
