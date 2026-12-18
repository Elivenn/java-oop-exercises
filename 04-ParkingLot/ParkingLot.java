public class ParkingLot {
    private int[][] spots;
    private static int totalLots =0 ;

    public ParkingLot(int floors, int spotsPerFloor) {
        this.spots =  new int[floors][spotsPerFloor];
        totalLots++;
    }
    
    public boolean park(int floor,int spot){
        if(floor>=spots.length || spot>=spots[0].length){
            System.out.println("Invalid spot!");
            return false; 
        }
        if(spots[floor][spot]==1){
            System.out.println("Spot already taken!");
            return false;
        }
        spots[floor][spot]=1;
        return true;
    }
    
    public void leave(int floor,int spot){
        spots[floor][spot]=0;
    }
    
    public int countFree(){
        int free =0;
        for(int i = 0; i<spots.length; i++){
            for(int j = 0;j<spots[0].length;j++){
                if(spots[i][j]==0){
                    free++;
                }
            }
        }
        return free;
    }
    
    public void showLot(){
        for(int i = 0;i<spots.length;i++){
            for(int j = 0;j<spots[0].length;j++){
                System.out.print(spots[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static int getTotalLots(){
        return totalLots;
    }
}
