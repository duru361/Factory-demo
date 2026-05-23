import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Factory {
    private ArrayList<Computer> computers;
    private HashMap<String,Computer> computerMap;

    public Factory(){
        this.computers=new ArrayList<>();
        this.computerMap=new HashMap<>();
    }
    public ArrayList<Computer> getComputerList() {
        return this.computers;
    }
    public void addComputer(Computer c){
        computers.add(c);
        computerMap.put(c.getId(),c);
    }
    public void removeComputerId(String id){
        Computer computerToRemove=computerMap.get(id);
        if(computerToRemove!=null){
            computerMap.remove(id);
            computers.remove(computerToRemove);
            System.out.println("Computer has been removed!");
        }
        else System.out.println("Computer is not found!");
    }
    public void printAllComputers() {
        for (Computer c : computers) {
            System.out.println("ID: " + c.getId());
            System.out.println("Brand: " + c.getBrand());
            System.out.println("Price: " + c.getTotalComponentPrice());
            System.out.println("---------------------------------");
        }
    }
    public void sortComputers(){
        Collections.sort(computers);
    }
    public double executeOperation(Computer c,PriceOperation op){
        return op.apply(c);
    }
    public void sortByHighestPrice(){
        Collections.sort(computers,(c1,c2)->{
            return Double.compare(c2.calculatePrice(), c1.calculatePrice());
        });
    }
}
