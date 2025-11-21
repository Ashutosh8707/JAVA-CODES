public class oops7{
    String designation;
    int age;
    String institute;

     oops7(String n, int a, String i){
        designation = n;
        age = a;
        institute = i;
    }
    void display(){
        System.out.println(designation+  age + institute);
    }
    public static void main(String[] args) {
         oops7 s1 = new oops7("Ashutosh  ", 20  , "  Gla");
         oops7 s2 = new oops7("Shankyyy  ", 18  , "  Gla");
         s1.display();
         s2.display();
    }
  
