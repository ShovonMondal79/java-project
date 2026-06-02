import java.util.Scanner;

public class StringTask {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();
        String low = str.toLowerCase();
        int x = str.length();
        for(int i=0; i<x; i++){
            char ch = low.charAt(i);
            if(ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u' && ch!='y'){
                System.out.print(".");
                System.out.print(ch);
            }
        }      
    }
}
