package Telusko.OOPS.Encapsulation;
class Student
{
    private int age;

    //setter
    void setAge(int age)
    {
        this.age = age;//shadowing problem
    }
    //getter
    int getAge()
    {
        return age;
    }
}
public class _03_ShadowingProblem {
    public static void main(String[] args) {
        Student stu1 = new Student();
        stu1.setAge(45);
        System.out.println(stu1.getAge());
        Student stu2 = new Student();
        stu2.setAge(44);
        System.out.println(stu2.getAge());
    }
}
