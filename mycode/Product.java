public class Product{
    String code;
    String description;
    double price;
    public Product (String initialCode,String initialDescription,double initialPrice){
        this.code = initialCode;
        this.description = initialDescription;
        this.price = initialPrice;

    }
    public String getCode(){
        return code;
    }
    public String getDescription(){
        return description;
    }
    public double getPrice(){
        return price;
    }

    public boolean equals(Object object){
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Product other = (Product) object;
        return code != null && code.equals(other.code);
    }
    public String toString(){
        return code+"_"+description + "_" + price;
    }
}