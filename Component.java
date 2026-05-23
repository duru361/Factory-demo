public abstract class Component {
    private String modelName;
    private double price;
    private double powerUsage;
    public Component(String modelName,double price,double powerUsage){
        this.modelName=modelName;
        this.price=price;
        this.powerUsage=powerUsage;
    }

    public String getModelName() {
        return modelName;
    }

    public double getPowerUsage() {
        return powerUsage;
    }

    public double getPrice() {
        return price;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public void setPowerUsage(double powerUsage) {
        this.powerUsage = powerUsage;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public abstract void upgradeSpecs();
    public abstract String getType();
    public String toString(){
        return "model name: "+modelName+"--- price: "+price+"--- power usage: "+powerUsage;
    }






}
