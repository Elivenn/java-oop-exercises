public class Course {
    private String courseName;
    private Student[] students;

    public Course(String courseName, Student[] students) {
        this.courseName=courseName;
        this.students=students;
    }
    
    public void showStudents(){
        System.out.println("=== " + this.courseName + " ===");
        for(Student students: students){
            System.out.println(students.toString());
        }
    }
    
    public double getAverage(){
        int totalGrade=0;
        int totalStudents = 0;
        for(Student student:students){
            totalGrade+=student.getGrade();
            totalStudents++;
        }
        return (double)totalGrade/totalStudents;
    }
    
    public Student getTopStudent(){
        int max = -1;
        int maxIndex = -1;
        for(int i = 0;i<this.students.length;i++){
            if(this.students[i].getGrade()>max){
                max=this.students[i].getGrade();
                maxIndex=i;
            }
        }
        return this.students[maxIndex];
    }
    
    public int countPassed(){
        int count = 0;
        for(Student student:students){
            if(student.getGrade()>=50){
                count++;
            }
        }
        return count;
    }
}
