public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", 1, 70),
            new Student("Ayşe", 2, 45),
            new Student("Can", 3, 90),
            new Student("Deniz", 4, 55)
        };
        
        Course course = new Course("SENG201", students);
        System.out.println("Total students: " + Student.getTotalStudents());
    
        course.showStudents();
        System.out.println("Average: " + String.format("%.2f",course.getAverage()));
        System.out.println("Top student: " + course.getTopStudent().getName());
        System.out.println("Passed: " + course.countPassed());
        students[1].setGrade(150);
        students[1].setGrade(60);
        System.out.println(students[1].toString());
        System.out.println("New Average: " + String.format("%.2f",course.getAverage()));
    }
}
