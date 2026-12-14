package Telusko.OOPS.Encapsulation;
class Book
{
   private int pageNum;
   //setter
   void setPageNum(int pgNo)
   {
       if (pgNo>=0) {
           pageNum=pgNo;
       }
       else
       {
           System.out.println("Kindly add non zero number");
       }
   }

    void disp(){
        System.out.println("Java and Inheritance is present in page num : "+ pageNum);
    }
    //getter
    int getPageNum()
    {
        return pageNum;
    }

}
public class _01_EncapBook {
    public static void main(String[] args) {
        Book book = new Book();
//        book.pageNum = -4;
        book.setPageNum(4);
//        System.out.println(book.pageNum);
        System.out.println(book.getPageNum());
        book.disp();
    }
}
