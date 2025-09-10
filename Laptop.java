import java.util.ArrayList;

public class Laptop extends Product{
    private String processor;
    private double screenSize,weight;
    private static ArrayList<Laptop> laptopList = new ArrayList<>();


    public Laptop(int id, int storage, int ram, int instock, double price, String name, String company) {
        super(id, storage, ram, instock, price, name, company);
        laptopList.add(this);
        this.processor = processor;
        this.screenSize = screenSize;
        this.weight = weight;
    }

    public String getProcessor() {
        return processor;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(double screenSize) {
        this.screenSize = screenSize;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
    public static void printLaptopList() {
       bubbleSort(laptopList);
    }
    public static void addLaptop(Laptop laptop) {
        laptopList.add(laptop);
    }
    public static void removeLaptopById(int id) {
        Laptop laptopToRemove = null;
        for (Laptop laptop : laptopList) {
            if (laptop.getId() == id) {
                laptopToRemove = laptop;
                break;
            }
        }
        if (laptopToRemove != null) {
            laptopList.remove(laptopToRemove);
            System.out.println("Laptop with id " + id + " has been removed.");
        } else {
            System.out.println("No Laptop found with id " + id);
        }
    }
    public static void bubbleSort(ArrayList<Laptop> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getId() > list.get(j + 1).getId()) {
                    Laptop temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        // Print the sorted list
        for (Laptop lap : list) {
            System.out.println(lap);
        }
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    @Override
    public String toString() {
        return "Laptop{" +super.toString()+
                ",processor='" + processor + '\'' +
                ", screenSize=" + screenSize +
                ", weight=" + weight +
                '}';
    }
}
