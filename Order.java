import java.util.ArrayList;

public class Order {
    private int order_Id;
    private int quantity;
    private String custname;
    private String prodname;
    private double price;

    // Static ArrayList to store all Order instances
    private static ArrayList<Order> orderList = new ArrayList<>();

    // Constructor

    public Order() {
    }

    public Order(int order_Id, int quantity, String custname, String prodname, double price) {
        this.order_Id = order_Id;
        this.quantity = quantity;
        this.custname = custname;
        this.prodname = prodname;
        this.price = price;
        // Add this order to the static list
        orderList.add(this);
    }

    public double getPrice() {
        return price;
    }

    public static ArrayList<Order> getOrderList() {
        return orderList;
    }

    public static void setOrderList(ArrayList<Order> orderList) {
        Order.orderList = orderList;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getters and Setters
    public int getOrder_Id() {
        return order_Id;
    }

    public void setOrder_Id(int order_Id) {
        this.order_Id = order_Id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCustname() {
        return custname;
    }

    public void setCustname(String custname) {
        this.custname = custname;
    }

    public String getProdname() {
        return prodname;
    }

    public void setProdname(String prodname) {
        this.prodname = prodname;
    }

    // Method to calculate the total price (just an example price per unit)

public double calculateTotal() {
    double total = 0;
   total = this.getQuantity() * this.getPrice();
    return total;
}
    public static void addorder(Order order) {
        orderList.add(order);
    }

    // Static method to print all orders in the orderList
    public static void printOrderList() {
        bubbleSort(orderList);
        for (Order order : orderList) {
            System.out.println("Order ID: " + order.getOrder_Id() +
                    ", Customer: " + order.getCustname() +
                    ", Product: " + order.getProdname() +
                    ", Quantity: " + order.getQuantity() +
                    ", Total: " + order.calculateTotal());
        }
    }
    public static void bubbleSort(ArrayList<Order> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).getOrder_Id() > list.get(j + 1).getOrder_Id()) {
                    Order temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        // Print the sorted list
        for (Order or : list) {
            System.out.println(or);
        }
    }
    // Static method to remove an order by its ID
    public static void removeById(int order_Id) {
        for (Order order : orderList) {
            if (order.getOrder_Id() == order_Id) {
                orderList.remove(order);
                System.out.println("Order with ID " + order_Id + " removed.");
                return; // Exit after removing the order
            }
        }
        System.out.println("Order with ID " + order_Id + " not found.");
    }
}




