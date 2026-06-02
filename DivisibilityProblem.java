import java.util.Scanner;
public class DivisibilityProblem {
public static void main(String[] args) {
    //this code run code forces to get time limit
    Scanner input = new Scanner(System.in);           
    int t = input.nextInt();
    int[] arr = new int[t]; 

    for(int i=0;i<t;i++){ 

        int x = input.nextInt();
        int y = input.nextInt();
        int a,b;  

        if(x%y==0){
            arr[i]=0;
        }
        else if(x<y){
            arr[i]=y-x;
        }
        else{
            for(int j=1;;j++){
            a=y*j;
            if(a>x){
            break;
            }
            }
            b=a-x;
            arr[i]=b;
        }
    }       
        for(int i=0;i<t;i++){
        System.out.println(arr[i]);
        }   
}
}
