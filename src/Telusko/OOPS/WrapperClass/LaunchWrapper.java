package Telusko.OOPS.WrapperClass;

public class LaunchWrapper {
    public static void main(String[] args) {
        int a = 10;
        System.out.println("a " + a);
        Integer i = new Integer(10);//This passing of the value in constructor is Deprecated
        System.out.println("i " + i);
        Integer I = Integer.valueOf(10);
        System.out.println("I " + I);//Here we are using Static method in which a  variable is declared and holding the value and we are calling or invoking it directly by calling the class Integer and not making any object
    }
}
