package staff;
import model.Person;
public class Teacher extends Person{
    private String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject=subject;
    }
    
    @Override
    public void introduce(){
        super.introduce();
        System.out.println("Subject: " + this.subject);
    }
    
    public void teach(){
        System.out.println(name + " teaches " + this.subject + ".");
    }
    
    
}
