public class Student {
    private String name;
    private int id;
    private int grade;
    private static int totalStudents;

    public Student(String name,int id,int grade) {
        this.name=name;
        this.id=id;
        this.grade=grade;
        totalStudents++;
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getId(){
        return this.id;
    }
    
    public int getGrade(){
        return this.grade;
    }
    
    public void setGrade(int grade){
        if(grade<0 || grade>100){
            System.out.println("Invalid grade! Value not changed.");
        }else{
            this.grade=grade;
        }
    }
    
    public static int getTotalStudents(){
        return totalStudents;
    }
    
    public String toString(){
        return this.name + " (" + this.id + "): " + this.grade;
    }
    
    
}
