package module3;

public class Employee {
    private int salary;
    private String name;

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setName("Rahul");

        System.out.println("Name: " + e.getName());
    }
}
 
