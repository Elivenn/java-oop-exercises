public abstract class Device {
    String name;
    int power;

    public Device(String name,int power) {
        this.name=name;
        this.power=power;
        System.out.println("Device created: " + this.name);   
    }
    
    public abstract String getInfo();
    
    public void showInfo(){
        System.out.println(getInfo());
    }
    
    
}
