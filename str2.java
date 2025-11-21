import java.util.Scanner;
public class str2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element= ");
        String a = sc.next();
        int len = a.length();
        for(int i = 0; i < len; i++) {
         System.out.println(a.charAt(i)); 
         
        }
        System.out.println(a.indexOf("s"));
        System.out.println("Upper case is= " + a.toUpperCase());
        System.out.println("Lower case is= " + a.toLowerCase());
        StringBuilder str = new StringBuilder();
        String c = sc.next();
        str = str.append(c);
        System.out.println("New word is= " + c);
    }
}
