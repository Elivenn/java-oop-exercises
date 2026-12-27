public class Main {
    public static void main(String[] args) {
        int total_payroll = 0;
        int max = -1;
        int index = 0;
        int id = -1;
        Employee[] employees = {
            new Manager("Alice", 5000, 1000),
            new Developer("Bob", 4000, 10),
            new SeniorDeveloper("Carol", 4500, 20, 3)
        };
        for(Employee employee : employees){
            employee.showInfo();
            total_payroll += employee.calculateSalary();
            if(employee.calculateSalary()>max){
                max = employee.calculateSalary();
                id=index;
            }
            index++;
        }
        System.out.println("Total payroll: " + total_payroll);
        System.out.println("Highest paid: " + employees[id].getName());
        
        
    }
    
}
