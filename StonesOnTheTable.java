import java.util.Scanner;

public class StonesOnTheTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        String s = input.next();
        char[] c = new char[x];
        int count = 0;

        for(int i=0;i<x;i++){
            c[i] = s.charAt(i);
            
        }

        for(int i=0;i<x-1;i++){
            if(c[i]==c[i+1]){
                count++;
            }  
        }
        
        System.out.println(count);  
    }
}
