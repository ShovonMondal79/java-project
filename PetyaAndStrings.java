import java.util.Scanner;

public class PetyaAndStrings {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String s1 = input.next();
        String s2 = input.next();

        String s3 = s1.toLowerCase();
        String s4 = s2.toLowerCase();

        if(s3.compareTo(s4) < 0){
            System.out.println("-1");
        }
        else if(s3.compareTo(s4) > 0){
            System.out.println("1");
        }
        else{
            System.out.println(0);
        }
    }
}
