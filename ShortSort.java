import java.util.Scanner;

public class ShortSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        String[] arr = new String[t];
        for(int i=0;i<t;i++){
            String s = input.next();
            if(s.equals("abc")||s.equals("acb")
                ||s.equals("cba")||s.equals("bac")){

                arr[i]="YES";
                //System.out.println("Yes");
            }
            else{
                arr[i]="NO";
                //System.out.println("no");
            }
        }
        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
        }
    }
}
