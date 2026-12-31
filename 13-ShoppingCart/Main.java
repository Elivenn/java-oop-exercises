public class Main {
    public static void main(String[] args) {
        Book book = new Book("Dune",200.0);
        Laptop laptop = new Laptop("Zenbook", 20000.0, 16);
        Book book2 = new Book("Neuromancer",150.0);
        
        Product[] products = {book,laptop,book2};
        Cart cart = new Cart("Elif",products);
        
        System.out.println("Products created: " + Product.getProductCount());
        cart.showCart();
        
        System.out.println("Total: " + String.format("%.2f", cart.getTotal()));
    }
    
}
