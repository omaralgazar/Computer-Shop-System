import java.util.ArrayList;

public class Employee {
    private String name, address, nationality, rank, job;
    private int id;
    private double age, salary, bonus, deduction;

    // Static ArrayList to store employee objects
    static ArrayList<Employee> employees = new ArrayList<>();

    // Default constructor
    public Employee() {
        super();
    }

    // Parameterized constructor
    public Employee(String name, int id, double age, String address, String nationality, String rank, String job, double salary, double bonus, double deduction) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.address = address;
        this.nationality = nationality;
        this.rank = rank;
        this.job = job;
        this.salary = salary;
        this.bonus = bonus;
        this.deduction = deduction;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAge() {
        return age;
    }

    public void setAge(double age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double getDeduction() {
        return deduction;
    }

    public void setDeduction(double deduction) {
        this.deduction = deduction;
    }

    public static ArrayList<Employee> getEmployees() {
        return employees;
    }

    public static void setEmployees(ArrayList<Employee> employees) {
        Employee.employees = employees;
    }

    // Add a new employee
    public static void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println("Employee added successfully.");
    }

    // Remove an employee by ID
    public static void removeEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.id == id) {
                employees.remove(employee);
                System.out.println("Employee with ID " + id + " has been removed.");
                return;
            }
        }
        System.out.println("No employee found with ID: " + id);
    }

    // Print employee details by ID
    public static void printEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.id == id) {
                System.out.println(employee.displayEmployeeDetails());
                return;
            }
        }
        System.out.println("No employee found with ID: " + id);
    }

    // Display all employees
    public static void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees to display.");
        } else {
            for (Employee employee : employees) {
                System.out.println(employee.displayEmployeeDetails());
                System.out.println("------------------------");
            }
        }
    }

    // Display employee details as a string
    public String displayEmployeeDetails() {
        return "Employee{" +
                "Name='" + name + '\'' +
                ", ID=" + id +
                ", Age=" + age +
                ", Address='" + address + '\'' +
                ", Nationality='" + nationality + '\'' +
                ", Rank='" + rank + '\'' +
                ", Job='" + job + '\'' +
                ", Salary=" + salary +
                ", Bonus=" + bonus +
                ", Deduction=" + deduction +
                '}';
    }
}
