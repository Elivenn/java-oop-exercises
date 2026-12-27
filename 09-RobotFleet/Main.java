public class Main {

    public static void main(String[] args) {
        CleanerRobot clean = new CleanerRobot("Cleo", 80, 0);
        DroneRobot drone = new DroneRobot("Zip",90,0);
        Robot[] robots = {clean,drone};
        for(Robot robot: robots){
            robot.performTask();
        }
        clean.recharge(40);
        drone.recharge(5);
        
        for(Robot robot:robots){
            robot.showInfo();
        }
    }
}
