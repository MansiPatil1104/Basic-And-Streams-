public class Employee {
    public String name;
    public Integer salary;
    public Integer id;

    public Employee(String name, Integer salary, Integer id) {
        this.name = name;
        this.salary = salary;
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public Integer getSalary() {
        return salary;
    }

    public Integer getid() {
        return id;
    }
}
