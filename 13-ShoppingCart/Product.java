public abstract class Product {
    private String name;
    private double price;
    private static int productCount = 0;

    public Product(String name, double price) {
        this.name=name;
        this.price=price;
        productCount++;
    }
    
    public String getName(){
        return this.name;
    }
    
    public double getPrice(){
        return this.price;
    }
    
    public abstract double getFinalPrice();
    
    public static int getProductCount(){
        return productCount;
    }
    
    public String toString(){
        return this.name + " - " + getFinalPrice() + " TL";
    }
}
