public class Lamp extends Device implements Switchable,Dimmable{
    boolean isOn = false;
    int brightness =0 ;

    public Lamp(String name,int power) {
        super(name, power);
    }
    
    
    public void turnOn(){
        isOn = true;
        System.out.println(this.name + " is ON");
    }
    public void turnOff(){
        isOn = false;
        System.out.println(this.name + " is OFF");
    }
    
    public void setBrightness(int level){
        if(level<0||level>100){
            System.out.println("Invalid brihtness!");
        }else{
            brightness = level;
            System.out.println(this.name + " brightness: " + level); 
        }
    }
    
    public String getInfo(){
        return "Lamp " + this.name + " | " + this.power + "W | " + (isOn ? "ON" : "OFF") + " | Brightness: " + brightness;
    }
    
    
}
