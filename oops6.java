import java.util.Scanner;
    public class oops6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number = ");
        int number = sc.nextInt();
        int sum = Sum(number);
        System.out.println("The sum of the first " + number + " natural numbers is: " + sum);
    }
}
