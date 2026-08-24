import java.util.*;
class Person{
    private String name;
    Person(String name){this.name=name;}
    Person(){this.name="Anonymous";}
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
class Employee extends Person{
    private double salary;
    private int startYear;
    private String insNum;
    public Employee(String name, double salary, int startYear, String insNum) {
        super(name);
        this.salary = salary;
        this.startYear = startYear;
        this.insNum = insNum;
    }
    public Employee(double salary, int startYear, String insNum) {
        this.salary = salary;
        this.startYear = startYear;
        this.insNum = insNum;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public int getStartYear() {
        return startYear;
    }
    public void setStartYear(int startYear) {
        this.startYear = startYear;
    }
    public String getInsNum() {
        return insNum;
    }
    public void setInsNum(String insNum) {
        this.insNum = insNum;
    }
}
public class TestEmployee {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Employee emp= new Employee("RIshav", 77777, 2027, "12354dshag@hjsdgfh");
        System.out.println(emp.getName());
        System.out.println(emp.getSalary());
        System.out.println(emp.getStartYear());
        System.out.println(emp.getInsNum());
    }
}
