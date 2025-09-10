import java.sql.SQLOutput;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("<<<Store Management System>>>");

            System.out.print("1- Edit a Product.\n" +
                    "2- Buy Product.\n" +
                    "3- Employees.\n" +
                    "4- Exit Enter 0");

            int s1 = scanner.nextInt();
            switch (s1) {
                case 0:
                    System.out.println("Exit from the system");
                    running = false;
                    break;
                case 1:
                    System.out.print("1-Add a PC\n" +
                            "2-Add a Laptop\n" +
                            "3-Add a Phone\n" +
                            "4-Delete a Pc\n"+
                            "5-Delte a Laptop\n" +
                            "6-Delete a Phone\n"+
                            "7-Print All Products");
                    int s2 = scanner.nextInt();
                    switch (s2) {
                        case 1:
                            // Create a PC
                            System.out.println("Enter details for PC:");
                            System.out.print("ID: ");
                            int pcId = scanner.nextInt();

                            System.out.print("Storage: ");
                            int pcStorage = scanner.nextInt();

                            System.out.print("RAM: ");
                            int pcRam = scanner.nextInt();

                            System.out.print("In stock: ");
                            int pcinstock = scanner.nextInt();

                            scanner.nextLine(); // Consume newline left-over

                            System.out.print("Name: ");
                            String pcname = scanner.nextLine();

                            System.out.print("Price: ");
                            int pcPrice = scanner.nextInt();

                            scanner.nextLine(); // Consume newline again

                            System.out.print("Brand: ");
                            String pcBrand = scanner.nextLine();

                            System.out.print("Processor: ");
                            String processor = scanner.nextLine();

                            Pc pc = new Pc(pcId, pcStorage, pcRam, pcinstock, pcPrice, pcname, pcBrand, processor);
                            System.out.println("PC created: " + pc);

                            break;

                        case 2:
                            // Create a Laptop
                            System.out.println("\nEnter details for Laptop:");
                            System.out.print("ID: ");
                            int laptopId = scanner.nextInt();
                            System.out.print("Storage: ");
                            int laptopStorage = scanner.nextInt();
                            System.out.print("RAM: ");
                            int laptopRam = scanner.nextInt();
                            System.out.print("In stock: ");
                            int laptopinstock = scanner.nextInt();
                            System.out.print("Price: ");
                            int laptopPrice = scanner.nextInt();
                            System.out.print("Name: ");
                            String laptopName = scanner.next();
                            scanner.nextLine();
                            System.out.print("Brand: ");
                            String laptopBrand = scanner.nextLine();
                            Laptop laptop = new Laptop(laptopId, laptopStorage, laptopRam, laptopinstock, laptopPrice, laptopName, laptopBrand);
                            System.out.print("Screen Size: ");
                            laptop.setScreenSize(scanner.nextDouble());
                            System.out.print("Processor: ");
                            laptop.setProcessor(scanner.next());
                            System.out.print("Weight: ");
                            laptop.setWeight(scanner.nextInt());

                            System.out.println("Laptop created: " + laptop);

                            break;
                        case 3:
                            // Create a Phone
                            System.out.println("\nEnter details for Phone:");
                            System.out.print("ID: ");
                            int phoneId = scanner.nextInt();
                            System.out.print("Storage: ");
                            int phoneStorage = scanner.nextInt();
                            System.out.print("RAM: ");
                            int phoneRam = scanner.nextInt();
                            System.out.print("In stock: ");
                            int phoneinstock = scanner.nextInt();
                            System.out.print("Price: ");
                            int phonePrice = scanner.nextInt();
                            System.out.print("Name: ");
                            String phonename = scanner.next();
                            scanner.nextLine();
                            System.out.print("\n Brand: ");
                            String phoneBrand = scanner.next();
                            scanner.nextLine();
                            Phone phone = new Phone(phoneId, phoneStorage, phoneRam, phoneinstock, phonePrice, phonename, phoneBrand);
                            System.out.print("Camera: ");
                            phone.setCamera(scanner.next());
                            scanner.nextLine();
                            System.out.print("Battery Life: ");
                            phone.setBatterylife(scanner.next());
                            System.out.println("Phone created: " + phone);

                            break;
                        case 4:
                            System.out.println("enter ID:");
                            int id4 = scanner.nextInt();
                            Pc.removePc(id4);
                            break;
                        case 5:
                            System.out.println("enter ID:");
                            int id5 = scanner.nextInt();
                            Laptop.removeLaptopById(id5);
                            break;
                        case 6:
                            System.out.println("enter ID:");
                            int id6 = scanner.nextInt();
                            Phone.removePhoneById(id6);
                            break;
                        case 7:
                            Pc.printPcList();
                            Laptop.printLaptopList();
                            Phone.printPhoneList();
                            break;
                    }
                break;
                case 2:
                    System.out.println("1-Buy a product\n"+
                                        "2-Delete product\n "+
                                        "3-Print Reciept");
                            int stock = scanner.nextInt();
                            switch (stock){
                            case 1:
                                Order o1 = new Order();


                                System.out.println("Enter OrderID:");
                                o1.setOrder_Id(scanner.nextInt());

                                System.out.println("Enter Customer Name:");
                                o1.setCustname(scanner.next());

                                System.out.println("Enter Product Name:");
                                o1.setProdname(scanner.next());

                                System.out.println("Enter Quantity:");
                                o1.setQuantity(scanner.nextInt());
                                System.out.println("Enter Price:");
                                o1.setPrice(scanner.nextDouble());

                                System.out.println("Total Price: " + o1.calculateTotal());

                                break;
                                case 2:
                                    System.out.println("Enter OrderID:");
                                    int id1 = scanner.nextInt();
                                    Order.removeById(id1);
                                    break;
                                case 3:
                                    Order.printOrderList();
                                    break;
                            }break;
                    case 3:
                    System.out.println("1- add employee.");
                    System.out.println("2- delete employee.");
                    System.out.println("3- search for employee.");
                    System.out.println("4- print all employees");
                    int s3=scanner.nextInt();
                    switch (s3) {
                        case 1:

                            System.out.println("enter Id");
                            int id1 = scanner.nextInt();
                            // Employee e1=new Employee();
                            Employee e1=new Employee() ;
                            e1.setId(id1);
                            System.out.println("enter Name");
                            String name1 = scanner.next();
                            e1.setName(name1);
                            scanner.nextLine();
                            System.out.println("enter Age");
                            double age1 = scanner.nextDouble();
                            e1.setAge(age1);

                            System.out.println("enter Address");
                            String address1 = scanner.next();
                            e1.setAddress(address1);
                            scanner.nextLine();
                            System.out.println("enter Nationality");
                            String nationality1 = scanner.next();
                            e1.setNationality(nationality1);
                            scanner.nextLine();
                            System.out.println("enter Rank");
                            String rank1 = scanner.next();
                            e1.setRank(rank1);
                            scanner.nextLine();
                            System.out.println("enter Job");
                            String jop1 = scanner.next();
                            scanner.nextLine();
                            System.out.println("enter Salary");
                            double salary1 = scanner.nextDouble();
                            e1.setSalary(salary1);
                            System.out.println("enter Bonus");
                            double bonus1 = scanner.nextDouble();
                            e1.setBonus(bonus1);

                            System.out.println("enter deduction");
                            double deduction1 = scanner.nextDouble();
                            e1.setDeduction(deduction1);
                            e1 = new Employee(name1, id1, age1, address1, nationality1, rank1, jop1, salary1, bonus1, deduction1);
                            System.out.println("The Employee was added successfully");
                            Employee.addEmployee(e1);
                            break;
                        case 2:
                            System.out.println("enter Id");
                            int id2 = scanner.nextInt();
                            Employee e2=new Employee();
                            e2.removeEmployeeById(id2);
                            break;
                        case 3:
                            System.out.println("enter Id");
                            int id3 = scanner.nextInt();
                            Employee e3=new Employee();
                            e3.printEmployeeById(id3);
                            break;
                        case 4:
                             Employee.displayAllEmployees();
                            break;

                    }
            }

        }

}
}