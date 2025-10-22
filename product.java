import java.lang.String;

public class product {
    private String name;
    private double price;
    protected product(String name, double price){
        this.name=name;
        this.price=price;
    }


    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    public String toString(){
        return name +"-$"+price;
    }
}