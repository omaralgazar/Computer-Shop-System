import java.util.ArrayList;
import java.util.List;

abstract class  Product {
    private int id,storage,ram,instock;
    private double price;
    private String name,company;
    static ArrayList<Product> products = new ArrayList<>();

    public Product(int id, int storage, int ram, int instock, double price, String name, String company) {
        this.id = id;
        this.storage = storage;
        this.ram = ram;
        this.instock = instock;
        this.price = price;
        this.name = name;
        this.company = company;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStorage() {
        return storage;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getInstock() {
        return instock;
    }

    public void setInstock(int instock) {
        this.instock = instock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }
    public static void  printProducts() {
       Pc.printPcList();
       Laptop.printLaptopList();
       Phone.printPhoneList();

    }




    @Override
    public String toString() {
        return
                "id=" + id+
                ", storage=" + storage +
                ", ram=" + ram +
                ", instock=" + instock +
                ", price=" + price +
                ", name='" + name + '\'' +
                ", company='" + company + '\''
                ;
    }
}
