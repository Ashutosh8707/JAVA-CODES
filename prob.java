import java.util.Scanner;
public class prob {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int coin = 0;
        for(int i = 1; i <=a ; i++){
            coin += i*i;
           
        }
         System.out.println(coin);
         sc.close();

    }
}
