import java.util.Scanner;
public class BeautifulMatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[][] M = new int[5][5];
        int x=0,y=0,move=0;

        //input A=[5][5]
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){
                M[i][j]=input.nextInt();
            }
        }
        
        //index of value: 1
        for(int i=0;i<5;i++){
            for(int j=0;j<5;j++){ 
              if(M[i][j]==1){
                  x=i;
                  y=j;
              }  
            }
        }
        
        //first 
        if(x<=2 && y<=2){
            for(int j=y;j<2;j++){
                move++;
                y++;
            }
            for(int i=x;i<2;i++){
                move++;
                x++;
            }
            System.out.println(move);
        }
    
        //second
        else  if(x<=2 && y>=2){
            for(int j=y;j>2;j--){
                move++;
                y--;
            }
            for(int i=x;i<2;i++){
                move++;
                x++;
            }
            System.out.println(move);
        }
    
        //third
        else  if(x>=2 && y<=2){
            for(int j=y;j<2;j++){
                move++;
                y++;
            }
            for(int i=x;i>2;i--){
                move++;
                x--;
            }
            System.out.println(move);
        }
    
        //fourth
        else  if(x>=2 && y>=2){
            for(int j=y;j>2;j--){
                move++;
                y--;
            }
            for(int i=x;i>2;i--){
                move++;
                x--;
            }
            System.out.println(move);
        }
            
    }
}
