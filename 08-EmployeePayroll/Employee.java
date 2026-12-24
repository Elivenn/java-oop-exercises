public abstract class Employee {
    int employeeID;
    String name;
    double baseSalary;

    public Employee(int employeeID,String name, double baseSalary) {
        this.employeeID=employeeID;
        this.name=name;
        this.baseSalary=baseSalary;
    }
    
    public abstract double calculateSalary();
    
    public void displayInfo(){
        System.out.println("Employee ID: " + this.employeeID);
        System.out.println("Name: " + this.name);
    }
    
    
}
