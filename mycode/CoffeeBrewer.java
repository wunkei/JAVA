public class CoffeeBrewer extends Product {
    String model,waterSupply;
    int numberOfCups;
    public CoffeeBrewer(String initialCode,String initialDescription,double initialPrice,String model,String waterSupply,int numberOfCups){
        super(initialCode, initialDescription, initialPrice);
        this.numberOfCups = numberOfCups;
        this.model = model;
        this.waterSupply = waterSupply;
    }

    public String getModel(){
        return model;
    }
    public String getWaterSupply(){
        return waterSupply;
    }
    public int getNumberOfCups(){
        return numberOfCups;
    }
    public String toString(){
        return code+"_"+description+"_"+price+"_"+model+"_"+waterSupply+"_"+numberOfCups;
    }
}
