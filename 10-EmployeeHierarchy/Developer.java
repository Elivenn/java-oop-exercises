public class Developer extends Employee{
    int overtimeHours;
    final int OVERTIME_RATE = 50;

    public Developer(String name,int baseSalary, int overtimeHours) {
        super(name,baseSalary);
        this.overtimeHours=overtimeHours;
        System.out.println("Developer created");
    }
    
    @Override
    public int calculateSalary(){
        return this.baseSalary + this.overtimeHours * OVERTIME_RATE;
    }
    
}
