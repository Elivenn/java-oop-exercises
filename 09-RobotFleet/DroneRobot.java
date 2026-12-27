public class DroneRobot extends Robot{
    int altitude;

    public DroneRobot(String name,int battery,int altitude) {
        super(name, battery);
        this.altitude=altitude;
    }
    
    @Override
    public void performTask(){
        this.altitude+= 50;
        this.battery -= 20;
        System.out.println(this.name + " is flying at " + this.altitude + " meters.");
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Altitude: " + this.altitude);
    }
}
