public class GPU extends Component {
    private double memorySize;

    public GPU(String modelName, double price, double powerUsage,double memorySize) {
        super(modelName, price, powerUsage);
        this.memorySize=memorySize;
    }
    @Override
    public void upgradeSpecs(){
        memorySize*=2;
    }
    @Override
    public String getType(){
        return "GPU";
    }
    @Override
    public String toString(){
        return "model name: "+getModelName()+"--- price: "+getPrice()+"--- power usage: "+getPowerUsage()+"--- memory size: "+memorySize;
    }

}
