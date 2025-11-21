public class Calculator {
 public static int calculationCount = 0;

   public static final double PI = 3.14159;

  public static int add(int a, int b) {
        calculationCount++; 
        return a + b;
    }
    public static double calculateCircleArea(double radius) {
        calculationCount++; 
        return PI * radius * radius;
    }

    public void displayCount() {
        System.out.println("Total calculations performed: " + calculationCount);
    }
    
    public static void main(String[] args) {

       int sum = Calculator.add(5, 7);
        System.out.println("The sum is: " + sum); 
        double area = Calculator.calculateCircleArea(10.0);
        System.out.println("The area is: " + area); 

      
        System.out.println("The value of PI is: " + Calculator.PI);

       
        System.out.println("Current calculation count: " + Calculator.calculationCount); 

      Calculator calc = new Calculator();
        calc.displayCount(); 
    }
}
