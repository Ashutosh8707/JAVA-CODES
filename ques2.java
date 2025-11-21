import java.util.Scanner;
public class ques2{

    public static String getWinningMove(String moveA) {
        Scanner sc = new Scanner(System.in);
        if (moveA.equals("rock")) {
            return "paper";
        } else if (moveA.equals("paper")) {
            return "scissors";
        } else if (moveA.equals("scissors")) {
            return "rock";
        } else {
            
            return "Invalid move";
        }
    }
 
}
 