import java.util.Scanner;

public class VladAndTheBestOfFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        char[] arr = new char[t];
        for(int j=0;j<t;j++){
            String s = input.next();
            int count1 = 0;
            int count2 = 0;

            for(int i=0;i<5;i++){
                char c = s.charAt(i);
                if(c == 65){
                    count1++;
                }
                if(c == 66){
                    count2++;
                }
            }

            if(count1>count2){
                arr[j] = 'A';
            }
            if(count1<count2){
                arr[j] = 'B';
            }
        }

        for(int j=0;j<t;j++){
            System.out.println(arr[j]);
        }
       
    }
}
