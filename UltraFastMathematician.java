import java.util.Scanner;

public class UltraFastMathematician {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String a = input.next();
        String b = input.next();
        
        int len = a.length();
        char[] arr1 = new char[len];
        char[] arr2 = new char[len];
        for(int i=0;i<len;i++){
            arr1[i]=a.charAt(i);
        }
        
        for(int i=0;i<len;i++){
            arr2[i]=b.charAt(i);
        }
        
        for(int i=0;i<len;i++){
            if(arr1[i]==arr2[i]){
                System.out.print("0");
            }
            else{
                System.out.print("1");
            }
        }
        
    }
}
