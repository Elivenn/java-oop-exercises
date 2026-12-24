public class PartTimeEmployee extends Employee{
    int workingHours;

    public PartTimeEmployee(int employeeID, String name, double baseSalary, int workingHours) {
        super(employeeID, name, baseSalary);
        this.workingHours=workingHours;
    }
    
    @Override
    public double calculateSalary(){
        return this.workingHours*this.baseSalary;
    }
    
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Working Hours: " + this.workingHours);
    }
    
}
