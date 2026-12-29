package model;
    
public class Person {
        protected String name;
        private int age;
        String schoolCode = "SCH-1";
        
        public Person(String name, int age){
            this.name=name;
            this.age=age;
        }
        
        public int getAge(){
            return this.age;
        }
        
        public void introduce(){
            System.out.println("I am " + this.name + " , age " + this.age);
        }
}



