import java.util.Scanner;

public class Lucky {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        String[] arr = new String[t];

        for(int i=0;i<t;i++){            
            int a = input.nextInt();
            int temp=a;
            int temp1=a;           
            int r,sum=0,Lsum=0;
                    
            while(temp!=0){
                r=temp%10;
                temp=temp/10;
                sum=sum+r;
            }
            
            for(int j=0;j<3;j++){
                
                r=temp1%10;
                temp1=temp1/10;
                Lsum=Lsum+r;
            }
            
            int Fsum=sum-Lsum;
            
            if(Fsum==Lsum){
                arr[i]="YES";
            }
            else{
                arr[i]="NO";
            }
        }
        
        for(int i=0;i<t;i++){
            System.out.println(arr[i]);
                    
        }
    }
}
