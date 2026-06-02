import java.util.Scanner;
public class HQ9 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String p = input.nextLine();
        int y = 2;
        int x = p.length();
        
        for(int i=0;i<x;i++){
            char c = p.charAt(i);
            int a = (int) c; //char convert to ascii value
            if(a==72 || a==81 || a==57){
                y = 5;
                break;
            }
            
        }
        
        if(y==5){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        
    }
}
