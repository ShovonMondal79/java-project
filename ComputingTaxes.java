import java.util.Scanner;
public class ComputingTaxes {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 0 to 3 status: ");
        int status = input.nextInt();
        System.out.print("Enter yearly salary: $");
        long salary = input.nextLong();
        double tax;
        /*  status 0 = Single
            status 1 = Married Filing Jointly
            status 2 = Married Filing Separately
            status 3 = Head of Household
        */
        if(status == 0){
            if(salary >= 372951){
                tax = ((double)(salary*35)/100);
                System.out.println("Tax = $"+tax);
            }
        
            else if(salary >= 171551){
                tax = ((double)(salary*33)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 82251){
                tax = ((double)(salary*28)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 33951){
                tax = ((double)(salary*25)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 8351){
                tax = ((double)(salary*15)/100);
                System.out.println("Tax = $"+tax);
            }

            else{
                tax = ((double)(salary*10)/100);
                System.out.println("Tax = $"+tax);
            }
        }

        if(status == 1){
            if(salary >= 372951){
                tax = ((double)(salary*35)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 208851){
                tax = ((double)(salary*33)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 137051){
                tax = ((double)(salary*28)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 67901){
                tax = ((double)(salary*25)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 16701){
                tax = ((double)(salary*15)/100);
                System.out.println("Tax = $"+tax);
            }

            else{
                tax = ((double)(salary*10)/100);
                System.out.println("Tax = $"+tax);
            }
        }
            
        if(status == 2){
            if(salary >= 186476){
                tax = ((double)(salary*35)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 104426){
                tax = ((double)(salary*33)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 68526){
                tax = ((double)(salary*28)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 33951){
                tax = ((double)(salary*25)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 8351){
                tax = ((double)(salary*15)/100);
                System.out.println("Tax = $"+tax);
            }

            else{
                tax = ((double)(salary*10)/100);
                System.out.println("Tax = $"+tax);
            }
        }
            
        if(status == 3){
            if(salary >= 372951){
                tax = ((double)(salary*35)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 190201){
                tax = ((double)(salary*33)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 117451){
                tax = ((double)(salary*28)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 45501){
                tax = ((double)(salary*25)/100);
                System.out.println("Tax = $"+tax);
            }

            else if(salary >= 11951){
                tax = ((double)(salary*15)/100);
                System.out.println("Tax = $"+tax);
            }

            else{
                tax = ((double)(salary*10)/100);
                System.out.println("Tax = $"+tax);
            }
        }
    }
}
