public abstract class Robot {
    String name;
    int battery;
    
    public Robot(String name,int battery){
        this.name=name;
        this.battery=battery;
    }
    
    public abstract void performTask();
    
    public void recharge(int amount){
        this.battery = this.battery+amount >100 ? 100: this.battery+amount;
        System.out.println(this.name + " recharged to " + this.battery +  "%.");
    }
    
    public void showInfo(){
        System.out.println("Robot: " + this.name);
        System.out.println("Battery: " + this.battery + "%");
    }
}
