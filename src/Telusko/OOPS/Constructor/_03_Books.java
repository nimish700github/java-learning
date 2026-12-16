package Telusko.OOPS.Constructor;
class Books
{
    private String authorName;
    private String bookName;
    private double cost;

    Books(String authorName, String bookName, double cost)
    {
        this();
        System.out.println("Param Constructor");
        this.authorName=authorName;
        this.bookName=bookName;
        this.cost=cost;
    }

    Books()
    {
        System.out.println("Zero Param Constructor");
        //super()
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getBookName() {
        return bookName;
    }

    public double getCost() {
        return cost;
    }
}
public class _03_Books {
    public static void main(String[] args) {
        Books bk1 = new Books("Nimish Mishra", "New Paradim of programming", 999);
        System.out.println(bk1.getAuthorName());
        System.out.println(bk1.getBookName());
        System.out.println(bk1.getCost());
    }
}
