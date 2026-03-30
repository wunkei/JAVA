public class Coffee extends Product {

    String origin,roast,flavor,aroma,acidity,body;

    public Coffee(String initialCode,String initialDescription,double initialPrice,String origin,String roast,String flavor,String aroma,String acidity,String body){
        super(initialCode,initialDescription,initialPrice);
        this.origin = origin;
        this.roast = roast;
        this.flavor = flavor;
        this.acidity = acidity;
        this.aroma = aroma;
        this.body = body;
    }
    public String getAcidity() {
        return acidity;
    }
    public String getAroma() {
        return aroma;
    }
    public String getBody() {
        return body;
    }
    public String getFlavor() {
        return flavor;
    }
    public String getOrigin() {
        return origin;
    }
    public String getRoast() {
        return roast;
    }
    public String toString(){
        return code+"_"+description+"_"+price+"_"+origin+"_"+roast+"_"+flavor+"_"+aroma+"_"+acidity+"_"+body;
    }

}
