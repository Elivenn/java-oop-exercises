public class Main {
    public static void main(String[] args) {
        Lamp lamp = new Lamp("Livingroom", 60);
        Fan fan = new Fan("Bedroom", 40);
        Device[] devices = {lamp,fan};
        
        for(Device d:devices){
            d.showInfo();
        }
        
        Switchable[] switchables = {lamp,fan};
        for(Switchable s: switchables){
            s.turnOn();
        }
        lamp.setBrightness(150);
        lamp.setBrightness(75);
        fan.turnOff();
        for(Device d: devices){
            d.showInfo();
        }
    }
    
}
