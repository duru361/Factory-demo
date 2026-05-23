public class RAM extends Component {
    private double capacityGB;

    public RAM(String modelName, double price, double powerUsage,double capacityGB) {
        super(modelName, price, powerUsage);
        this.capacityGB=capacityGB;
    }

    @Override
    public void upgradeSpecs() {
        capacityGB*=2;
    }

    @Override
    public String getType() {
        return "RAM";
    }
    @Override
    public String toString(){
        return "model name: "+getModelName()+"--- price: "+getPrice()+"--- power usage: "+getPowerUsage()+"--- memory size: "+capacityGB;
    }
}
