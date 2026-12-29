package model;
public class Student extends Person{
    private int studentId;
    private static int count=0;

    public Student(String name, int age, int studentId) {
        super(name,age);
        this.studentId=studentId;
        count++;
    }
    
    @Override
    public void introduce(){
        super.introduce();
        System.out.println("Student ID: " + this.studentId);
    }
    
    public void study(){
        System.out.println(this.name + " is studying.");
    }
    
    public static int getCount(){
        return count;
    }
    
    
}
