import java.util.Scanner;
public class SquareString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        String[] arr = new String[t];

        for(int j=0;j<t;j++){
            String s = input.next();
            String p="";
            String q="";
            int x = s.length();
            int y= x/2;
            if(x%2==0){
                for(int i=0;i<y;i++){
                    p = p+s.charAt(i);
                }
                for(int i=y;i<x;i++){
                    q=q+s.charAt(i);
                }
                
                if(p.equals(q)){
                    arr[j]="YES";
                }
                else{
                    arr[j]="NO";
                }   
            }
            else{
                    arr[j]="NO";
            }
        }

        for(int j=0;j<t;j++){
            System.out.println(arr[j]);
        }
            
    }
}
