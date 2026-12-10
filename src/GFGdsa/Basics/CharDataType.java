package GFGdsa.Basics;

public class CharDataType {
    public static void main(String[] args) {
        char ch = 'A';
        int x = ch; // implicit type casting
        System.out.println(x);


        char Ch = '$';
        int y = (int)Ch; // explicit type casting
        System.out.println(y);

        char nimish = '3';
        System.out.println((int)nimish);

        char cH = 'b';
        System.out.println(cH + 0);

        int X = 43;
        char CH = (char) X;
        System.out.println(CH);


    }
}
