package Telusko.OOPS.oopsFundamental;

class Student{
    String name;
    int age;
    int id;
    void studying(){
        System.out.println("Is Stidying");
    }
    void playing(){
        System.out.println("Is Playing");
    }
}

public class _01_StudentClass {
    public static void main(String[] args) {
        Student st = new Student();
        st.studying();
        st.playing();

    }
}
