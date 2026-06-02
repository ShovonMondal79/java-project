import java.util.Scanner;

public class MishkaandGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int countM = 0;
        int countC = 0;
        for(int i=1;i<=t;i++){
            int x = input.nextInt();
            int y = input.nextInt();
               
            if(x>y){
                countM++;
            }
            else if(x<y){
                countC++;
            }
        }

        if(countM>countC){
            System.out.println("Mishka");
        }
        else if(countM<countC){
            System.out.println("Chris");
        }
        else{
            System.out.println("Friendship is magic!^^");
        }
    }
}
