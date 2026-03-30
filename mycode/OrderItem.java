public class OrderItem {
    Product product;
    int quantity;

    public OrderItem(Product product,int quantity){
        this.product = product;
        this.quantity = quantity;
    }
    public Product getProduct(){
        return product;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public double getValue(){
        return getQuantity() * product.getPrice();
    }
    public String toString(){
        return quantity + " "+product.getCode()+ " "+product.getPrice();
    }
}
