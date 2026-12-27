public class Manager extends Employee{
    int  bonus;

    public Manager(String name,int baseSalary,int bonus) {
        super(name,baseSalary);
        this.bonus = bonus;
        System.out.println("Manager created");
    }
    
    @Override
    public int calculateSalary(){
        return this.baseSalary + this.bonus;
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Bonus: " + this.bonus);
    }
}
