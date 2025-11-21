public class oops {
    public static int fibo(int num) {
        if(num == 0 || num == 1){
            return num;
        }
        else {
            return fibo(num-1) + fibo(num-2);
        }
    }
    public static void main(String[] args) {
        System.out.println("fibo for #5 : " + fibo(2));
}
    }
public class oops {
    private String title;
    private String author;
    private double fee;
    private boolean isAvailable;

   public oops(String title, String author, double fee) {
        this.title = title;
        this.author = author;
        this.fee = fee;
        this.isAvailable = true;
    }

    public void borrowBook() {
        if (isAvailable) {
            this.isAvailable = false;
            System.out.println("The book '" + this.title + "' has been successfully borrowed.");
        } else {
            System.out.println("Sorry, the book '" + this.title + "' is currently not available.");
        }
    }

    
    public void returnBook() {
        if (!isAvailable) {
            this.isAvailable = true;
            System.out.println("The book '" + this.title + "' has been successfully returned.");
        } else {
            System.out.println("This book was not borrowed.");
        }
    }

    public String getTitle() {
        return title;
    }
     public String getAuthor() {
        return author;
    }
    public double getFee() {
        return fee;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
}


