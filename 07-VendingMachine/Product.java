public class Product {
    private String name;
    private int price;
    private int stock;

    public Product(String name,int price,int stock) {
        this.name=name;
        this.price=price;
        this.stock=stock;
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getPrice(){
        return this.price;
    }
    
    public int getStock(){
        return this.stock;
    }
    
    public void sell() throws Exception{
        if(stock==0){
            throw new Exception(this.name + " is out of stock");
        }
        this.stock--;
    }
    
    
}
