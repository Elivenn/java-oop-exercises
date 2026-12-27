public abstract class Employee {
    String name;
    int baseSalary;

    public Employee(String name, int baseSalary) {
        this.name=name;
        this.baseSalary = baseSalary;
        System.out.println("Employee created: "+ this.name);    
    }
    
    
    public abstract int calculateSalary();
    
    public String getName(){
        return this.name;
    }
    
    public void showInfo(){
        System.out.println("Name: " + this.name + " | Salary: " + calculateSalary());
    }
    
}
