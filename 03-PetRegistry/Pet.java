public class Pet {
    private String name;
    private int age;
    static private int totalPets = 0;

    public Pet() {
        this.name = "Unknown";
        this.age=0;
        totalPets++;
    }

    public Pet(String name) {
        this.name = name;
        this.age = 1;
        totalPets++;
    }

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
        totalPets++;
    }
    
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public void setAge(int age){
        if(age<0){
            System.out.println("Invalid age! Value not changed.");
        }else{
            this.age=age;
        }
    }
    
    public static int getTotalPets(){
        return totalPets;
    }
    
    public boolean olderThan(Pet other){
        return this.age>other.age;
    }
    
    public Pet birthday(){
        this.age++;
        return this;
    }
    
    public String toString(){
        return "Name: " + this.name + ", Age: " + this.age;
    }
    
}
