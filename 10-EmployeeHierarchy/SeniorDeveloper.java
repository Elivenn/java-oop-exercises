public class SeniorDeveloper extends Developer{
    int level;

    public SeniorDeveloper(String name,int baseSalary,int overtimeHours,int level) {
        super(name,baseSalary,overtimeHours);
        this.level=level;
        System.out.println("Senior Developer created");
    }
    
    @Override
    public int calculateSalary(){
        return super.calculateSalary() + this.level*200;
    }
    
    
}
