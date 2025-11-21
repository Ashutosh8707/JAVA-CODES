import java.util.Scanner;
class prg
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enetr yera= ");
        int year = sc.nextInt();

        if( year%4==0){
            System.out.println("Sheduled event");
        }
        else if(year%100==0){
            System.out.println("No event this year");

        }
        else if(year%400==0){
            System.out.println("No event this year");
        }
        else{
            System.out.println("No event this year");
        }

        }
    }
    
    



