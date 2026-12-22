public class VendingMachine {
    private Product[] products;
    private static int totalSales=0;

    public VendingMachine(Product[] products) {
        this.products = products;
    }
    
    public int buy(int index,int payment) throws Exception{
        if(index<0||index>= this.products.length){
            throw new Exception("Invalid product number");
        }
        if(payment<products[index].getPrice()){
            throw new Exception("Not enough money");
        }
        products[index].sell();
        totalSales++;
        return payment - products[index].getPrice();
    }
    
    public static int getTotalSales(){
        return totalSales;
    }
    
    
}
