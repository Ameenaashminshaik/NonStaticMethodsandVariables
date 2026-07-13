package nonStaticVariablesandMethods;

public class Employee {
    String employeeName;
    int employeeId;
    double employeeSalary;

    public void addEmployeeDetails(String employeeName, int employeeId, double employeeSalary) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.employeeSalary = employeeSalary;
    }

    public String displayDetails() {
        return "Employee Name: " + employeeName + ", ID: " + employeeId + ", Salary: " + employeeSalary;
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.addEmployeeDetails("John Doe", 101, 75000.0);
        System.out.println(emp.displayDetails());
    }
}