public class Laptop extends Computer implements Upgradable{

    public Laptop(String id, String brand, double basePrice) {
        super(id, brand, basePrice);
    }

    @Override
    public double calculatePrice() {
      return  getBasePrice()+(getBasePrice()*0.1);
    }
    @Override
    public String toString(){
        return  "id: "+getId()+"--- brand: "+getBrand()+"--- base price: "+getBasePrice()+"total cost: "+calculatePrice()+"--- components: "+getComponents();
    }

    @Override
    public void upgrade() {
        for (Component c:getComponents()){
            c.upgradeSpecs();
        }
    }

}
