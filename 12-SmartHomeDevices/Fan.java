public class Fan extends Device implements Switchable{
    boolean isOn = false;

    public Fan(String name,int power) {
        super(name, power);
    }
    
    public void turnOn(){
        isOn = true;
        System.out.println(this.name + " is ON");
    }
    
    public void turnOff(){
        isOn= false;
        System.out.println(this.name + " is OFF");
    }
    
    public String getInfo(){
        return "Fan " + this.name + " | " + this.power + "W | " + (isOn ? "ON" : "OFF");
    }
}
