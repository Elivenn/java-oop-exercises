public class CleanerRobot extends Robot{
    int roomsCleaned;

    public CleanerRobot(String name,int battery,int roomsCleaned) {
        super(name, battery);
        this.roomsCleaned=roomsCleaned;
    }
    
    @Override
    public void performTask(){
        this.roomsCleaned += 2;
        this.battery-=10;
        System.out.println(this.name + " cleaned 2 rooms.");
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Rooms Cleaned: " + this.roomsCleaned );
    }
    
}
