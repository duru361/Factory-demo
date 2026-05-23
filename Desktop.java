public class Desktop extends Computer implements Upgradable,PowerConsumable{

    public Desktop(String id, String brand, double basePrice) {
        super(id, brand, basePrice);
    }

    @Override
    public double calculatePrice() {
        return getBasePrice()+(getBasePrice()*0.05);
    }
    @Override
    public String toString(){
        return  "id: "+getId()+"--- brand: "+getBrand()+"--- base price: "+getBasePrice()+"total cost: "+calculatePrice()+"--- components: "+getComponents();
    }
    @Override
    public void upgrade() {
        setBasePrice(getBasePrice()*2);
        for (Component c:getComponents()){
            c.upgradeSpecs();
        }
    }

    @Override
    public double getPowerUsage() {
      for(Component c:getComponents()){
          c.setPowerUsage(c.getPowerUsage()*2);
      }
      return getTotalPowerUsage();
    }

}
