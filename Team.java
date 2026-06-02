import java.util.Scanner;
public class Team {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        int total=0;
        for(int i=0;i<t;i++){
            int x = input.nextInt();
            int y = input.nextInt();
            int z = input.nextInt();
            int sum = x+y+z;
            int count=0;
            if(sum>=2){
                count++;
            }
            total=total+count;
        }
        System.out.println(total);

    }
}
