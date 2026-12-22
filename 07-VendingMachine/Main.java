public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("Water", 10, 2);
        Product p2 = new Product("Chips", 25, 1);
        Product p3 = new Product("Cola", 30, 0);
        
        Product[] products = {p1,p2,p3};
        VendingMachine v = new VendingMachine(products);
        
        int[] choices  = {0, 1, 1, 2, 5, 0};
        int[] payments = {20, 30, 30, 50, 50, 5};
        
        for(int i = 0;i<choices.length;i++){
            try {
                int change = v.buy(choices[i], payments[i]);
                System.out.println("Bought. Change: " + change);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Attempt " + (i+1) + " done");
            }
        }
        
        System.out.println("Total sales: " + VendingMachine.getTotalSales());
        System.out.println("Water stock left: " + products[0].getStock());
    }
    
}
