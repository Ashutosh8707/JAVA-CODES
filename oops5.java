import java.util.Scanner;

class oops5 {
    public static int Sum(int number) {
        if (number == 1) {
            return 1;
        } else {
            return number + Sum(number - 1);
        }
    }
}
