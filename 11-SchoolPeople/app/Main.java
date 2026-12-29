package app;
import model.*;
import staff.Teacher;
public class Main {
    public static void main(String[] args) {
    Person[] people = new Person[3];
    people[0] = new Student("Ali", 20, 101);
    people[1] = new Teacher("Ms. Aylin", 40, "Math");
    people[2] = new Student("Deniz", 22, 102);
    
    for(Person p: people){
        p.introduce();
    }
    for(Person p: people){
        if(p instanceof  Student){
            Student s = (Student) p;
            s.study();
        }
        if(p instanceof Teacher){
            Teacher t = (Teacher) p;
            t.teach();
        }
    }
        try {
            Student s = (Student) people[1];
        } catch (ClassCastException e) {
            System.out.println("Cast failed: people[1] is not a Student");
        } finally {
            System.out.println("Cast test done");
        }
        
        System.out.println("Total students: " + Student.getCount());
        
    }
}
