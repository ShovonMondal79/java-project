import java.util.Scanner;

public class AntonAndDanik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        String s = input.next();
        char[] arr = new char[t];
        int A_count = 0;
        int D_count = 0;
        for(int i=0;i<t;i++){
            arr[i]=s.charAt(i);
            if(arr[i]=='A'){
                A_count++;
            }
            if(arr[i]=='D'){
                D_count++;
            }
        }
        if(A_count > D_count){
            System.out.println("Anton");
        }
        else if(A_count < D_count){
            System.out.println("Danik");
        }
        else{
            System.out.println("Friendship");
        }
        
    }
}
