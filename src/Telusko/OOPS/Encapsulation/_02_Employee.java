package Telusko.OOPS.Encapsulation;
class Employee
{
    private int id;
    private String name;
    //setter
    void setId(int i)
    {
        id=i;
    }
    void setName(String n)
    {
        name=n;
    }
    //getter
    int getId()
    {
        return id;
    }
    String getName()
    {
        return name;
    }
}
public class _02_Employee {
    public static void main(String[] args) {
        Employee emp=new Employee();
        emp.setId(4);
        emp.setName("Nimish");

        System.out.println(emp.getId());
        System.out.println(emp.getName());
    }
}
