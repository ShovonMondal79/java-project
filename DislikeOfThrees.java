import java.util.Scanner;

public class DislikeOfThrees {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        for(int i=1;i<=t;i++){
            int x = input.nextInt();
            int count=0;
            for(int j=1;;j++){
                if(j%3!=0 && j%10!=3){
                    count++;
                }
                if(count==x){
                    System.out.println(j);
                    break;
                }
            }
        }
    }
}
