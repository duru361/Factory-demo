public class FactoryDemo {
    public static void main(String[] args){
        CPU cpu=new CPU("A",10,5,8);
        GPU gpu=new GPU("B",60,10,128);
        RAM ram=new RAM("C",90,50,256);
        System.out.println(cpu.getType());
        System.out.println(cpu.toString());
        System.out.println(gpu.getType());
        System.out.println(gpu.toString());
        System.out.println(ram.getType());
        System.out.println(ram.toString());

        Laptop laptop=new Laptop("laptop","casper",12000);
        laptop.addComponent(gpu);
        Desktop desktop=new Desktop("desktop","hp",3000);
        desktop.addComponent(cpu);
        System.out.println(laptop.toString());
        System.out.println(desktop.toString());
        laptop.upgrade();
        desktop.upgrade();
        System.out.println(laptop.toString());
        System.out.println(desktop.toString());

        System.out.println(desktop.getPowerUsage());

        Factory factory=new Factory();
        factory.addComputer(laptop);
        factory.addComputer(desktop);
        factory.removeComputerId("jcvıfbn");

        System.out.println("--- Before Sorting ---");
        for (Computer c : factory.getComputerList()) {
            System.out.println(c.getBrand()+ " Price: " + c.calculatePrice());
        }

        factory.sortComputers();

        System.out.println("--- After Sorting ---");
        for (Computer c : factory.getComputerList()) {
            System.out.println(c.getBrand() + " Price: " + c.calculatePrice());
        }
        PriceOperation taxOp=(comp)->comp.calculatePrice()*0.18;
        PriceOperation discountOp=(comp)->comp.calculatePrice()*0.8;
        double tax=factory.executeOperation(laptop,taxOp);
        double discountedPrice=factory.executeOperation(desktop,discountOp);
        System.out.println("Tax: "+tax);
        System.out.println("Discounted price: "+discountedPrice);

        factory.sortByHighestPrice();
        System.out.println(laptop.getComponents());

    }
}
