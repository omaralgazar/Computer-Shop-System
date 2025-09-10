import java.util.ArrayList;

public class Pc extends Product {
    private String processor;
    private static ArrayList<Pc> pcList = new ArrayList<>();

    public Pc(int id, int storage, int ram, int instock, double price, String name, String company, String processor) {
        super(id, storage, ram, instock, price, name, company);
        this.processor = processor;
        pcList.add(this);
    }


    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public static ArrayList<Pc> getPcList() {
        return pcList;
    }

    public static void setPcList(ArrayList<Pc> pcList) {
        Pc.pcList = pcList;
    }

    public static void printPcList() {
       bubbleSort(pcList);
    }

    public static void removePc(int id) {
        Pc pcToRemove = null;
        for (Pc pc : pcList) {
            if (pc.getId() == id) {
                pcToRemove = pc;
                break;
            }
        }
        if (pcToRemove != null) {
            pcList.remove(pcToRemove);  // Remove the pc object from the list
            System.out.println("PC with id " + id + " has been removed.");
        } else {
            System.out.println("No PC found with id " + id);
        }
    }

    public static void addPc(Pc pc) {
        pcList.add(pc);
    }
    public static void bubbleSort(ArrayList<Pc> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getId() > list.get(j + 1).getId()) {
                    Pc temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        // Print the sorted list
        for (Pc pc : list) {
            System.out.println(pc);
        }
    }


    @Override
    public String toString() {
        return "Pc{" +super.toString()+
                ",processor='" + processor + '\'' +
                '}';
    }
}
