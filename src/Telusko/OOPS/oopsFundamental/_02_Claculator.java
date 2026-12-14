package Telusko.OOPS.oopsFundamental;
class Calc {
    int num1;
    int num2;

    void add() {
        num1 = 10;
        num2 = 20;
        int res = num1 + num2;
        System.out.println(res);
    }

    void sub(){
        int res = num1-num2;
        System.out.println(res);
    }
}
public class _02_Claculator {
    public static void main(String[] args) {
        Calc c = new Calc();
        c.add();
        for (int i = 0; i < 4; i++) {
            System.out.println(i);
        }
    }

}
