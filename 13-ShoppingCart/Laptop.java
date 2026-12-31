public class Laptop extends Product implements Discountable{
    int ram;

    public Laptop(String name, double price, int ram) {
        super(name, price);
        this.ram=ram;
    }
    
    @Override
    public double applyDiscount(double price){
        return price*0.9;
    }
    
    @Override
    public double getFinalPrice(){
        return applyDiscount(getPrice());
    }
    
    
}
