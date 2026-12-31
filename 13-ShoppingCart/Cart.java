public class Cart {
    private Product[] items;
    private String owner;

    public Cart(String owner, Product[] items) {
        this.owner=owner;
        this.items=items;
    }
    
    public void showCart(){
        System.out.println("Cart of " + this.owner + ": ");
        for(Product p : this.items){
            System.out.println(p);
        }
    }
    public double getTotal(){
        double total = 0;
        for(Product p : this.items){
            total+=p.getFinalPrice();
        }
        return total;
    }
    
    
    
}


