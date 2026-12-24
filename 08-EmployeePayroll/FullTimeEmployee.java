public class FullTimeEmployee extends Employee{
    double bonus;

    public FullTimeEmployee(int employeeID , String name , double baseSalary, double bonus) {
        super(employeeID, name, baseSalary);
        this.bonus=bonus;
    }
    
    @Override
    public double calculateSalary(){
        return this.baseSalary+this.bonus;
    }
    
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Bonus: " + this.bonus);
    }
    
    
    
}
