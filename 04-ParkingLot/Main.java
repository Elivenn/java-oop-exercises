public class Main {

    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot(2, 3);
        
        boolean parkSit;
        parkSit = parkingLot.park(0, 1);
        System.out.println("Park (0,1): " + parkSit);
        
        parkSit=parkingLot.park(0, 1);
        System.out.println("Park (0,1): " + parkSit);
        
        parkSit=parkingLot.park(1, 2);
        System.out.println("Park (1,2): " + parkSit);
        
        parkSit=parkingLot.park(2, 0);
        System.out.println("Park (2,0): " + parkSit);
        
        System.out.println("Free spots: " + parkingLot.countFree());
        parkingLot.showLot();
        parkingLot.leave(0, 1);
        System.out.println("Free spots after leaving: " + parkingLot.countFree());
        parkingLot.showLot();
        
        ParkingLot parkingLot2 = new ParkingLot(1, 1);
        System.out.println("Total lots: " + ParkingLot.getTotalLots());
    }
    
}
