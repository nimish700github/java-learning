package Telusko.OOPS.Constructor;
class Employee
{
    private int id;
    private String name;

    Employee(int id, String name)
    {
        this.id=id;
        this.name=name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
public class _01_Employee {
    public static void main(String[] args) {
        Employee emp = new Employee(5, "Nimish");
//        emp.setId(4);
//        emp.setName("Nimish");
        System.out.println(emp.getName());
        System.out.println(emp.getId());
    }
}
