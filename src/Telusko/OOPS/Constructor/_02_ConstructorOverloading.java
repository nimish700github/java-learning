package Telusko.OOPS.Constructor;

class Employee1
{
    private int id;
    private String name;

    Employee1(int id, String name)
    {
        System.out.println("Param Constructor");
        this.id=id;
        this.name=name;
    }

    Employee1()
    {
        System.out.println("Zero Param Constructor");
        id=6;
        name="Mishra";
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

public class _02_ConstructorOverloading {
    public static void main(String[] args) {
        Employee1 emp1 = new Employee1(5, "Nimish");
        System.out.println(emp1.getId());
        System.out.println(emp1.getName());
        System.out.println("************************************");
        Employee1 emp2 = new Employee1();
        System.out.println(emp2.getId());
        System.out.println(emp2.getName());
    }
}
