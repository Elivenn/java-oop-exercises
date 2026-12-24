public class Main {
    public static void main(String[] args) {
        FullTimeEmployee full = new FullTimeEmployee(1, "John", 3000, 500);
        PartTimeEmployee part = new PartTimeEmployee(2, "Anna", 20, 80);
        Employee[] employees = {full,part};
        for(int i = 0;i<employees.length;i++){
            employees[i].displayInfo();
            System.out.println("Salary: " + employees[i].calculateSalary());
            System.out.println();
        }
        
    }
    
}
