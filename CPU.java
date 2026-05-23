public class CPU extends Component {
    private double cores;

    public CPU(String modelName, double price, double powerUsage,double cores) {
        super(modelName, price, powerUsage);
        this.cores=cores;
    }
    @Override
    public void upgradeSpecs() {
        cores=2*cores;
    }

    @Override
    public String getType() {
        return "CPU";
    }
    @Override
    public String toString(){
        return "model name: "+getModelName()+"--- price: "+getPrice()+"--- power usage: "+getPowerUsage()+"--- cores: "+cores;
    }
}
