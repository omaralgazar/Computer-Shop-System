import java.util.ArrayList;

public class Phone extends Product{
    private String camera,batterylife;
    private static ArrayList<Phone> phoneList = new ArrayList<>();

    public Phone(int id, int storage, int ram, int instock, double price, String name, String company) {
        super(id, storage, ram, instock, price, name, company);
        phoneList.add(this);
        this.camera = camera;
        this.batterylife = batterylife;
    }

    public String getCamera() {
        return camera;
    }

    public void setCamera(String camera) {
        this.camera = camera;
    }

    public String getBatterylife() {
        return batterylife;
    }

    public void setBatterylife(String batterylife) {
        this.batterylife = batterylife;
    }
    public static void printPhoneList() {
        bubbleSort(phoneList);
    }
    public static void removePhoneById(int id) {
        Phone phoneToRemove = null;
        for (Phone phone : phoneList) {
            if (phone.getId() == id) {
                phoneToRemove = phone;
                break;
            }
        }
        if (phoneToRemove != null) {
            phoneList.remove(phoneToRemove);
            System.out.println("Phone with id " + id + " has been removed.");
        } else {
            System.out.println("No Phone found with id " + id);
        }
    }
    public static void addPhone(Phone phone) {
        phoneList.add(phone);
    }
    public static void bubbleSort(ArrayList<Phone> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getId() > list.get(j + 1).getId()) {
                    Phone temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        // Print the sorted list
        for (Phone ph : list) {
            System.out.println(ph);
        }
    }
    @Override
    public String toString() {
        return "Phone{" +super.toString()+
                ",camera='" + camera + '\'' +
                ", batterylife='" + batterylife + '\'' +
                '}';
    }
}
