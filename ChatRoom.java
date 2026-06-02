import java.util.Scanner;
public class ChatRoom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str = input.nextLine();//input ahhellllloou
        String str1="";
        String constant = "helo";
        int x = str.length();
        for(int i=0;i<x;i++){
            char ch = str.charAt(i);
            if(ch=='h' || ch=='e' || ch=='l' || ch=='o'){
            str1=str1+ch;//hhellllloo store
            }
        }
        int y = str1.length();
        String str2="";
        str2=str2+str1.charAt(0);
        for(int i=1;i<y;i++){
            if(str1.charAt(i) != str1.charAt(i-1)){
            str2=str2+str1.charAt(i);//helo store 
            }
        }
        System.out.println(str2);
        if(str2.equals(constant)){
            System.out.println("YES");
        }
        else{
           System.out.println("NO"); 
        }
    }
}
