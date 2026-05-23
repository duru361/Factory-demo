import java.util.ArrayList;

public abstract class Computer implements Comparable<Computer> {
    private String id;
    private String brand;
    private double basePrice;
    private ArrayList<Component> components;

    public Computer(String id,String brand,double basePrice){
        this.basePrice=basePrice;
        this.brand=brand;
        this.id=id;
        components=new ArrayList<>();
    }
    @Override
    public int compareTo(Computer other){
        if(calculatePrice()<other.calculatePrice()){
            return -1;
        }
        else if(calculatePrice()>other.calculatePrice()){
            return 1;
        }
        else return 0;
    }

    public String getId() {
        return id;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getBrand() {
        return brand;
    }

    public ArrayList<Component> getComponents() {
        return components;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setComponents(ArrayList<Component> components) {
        this.components = components;
    }
    public void addComponent(Component c){
        components.add(c);
    }
    public double getTotalComponentPrice(){
        double price=0;
        for(Component c:components){
           price+= c.getPrice();

        }
        return price;
    }
    public double getTotalPowerUsage(){

        double powerUsage=0;
        for(Component c:components){
            powerUsage+=c.getPowerUsage();
        }
        return powerUsage;
    }
    public abstract double calculatePrice();

    public String toString(){
        return "id: "+getId()+"--- brand: "+getBrand()+"--- base price: "+getBasePrice()+"--- components: "+getComponents();
    }

}
