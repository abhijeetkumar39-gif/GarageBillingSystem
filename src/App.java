import entity.Customer;
import entity.Vehicle;
import serviceOfEntities.BillingService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BillingService billingService = new BillingService();
        Customer customersBasedOnNum= null;
        Vehicle vehicleBasedOnNum= null;

        while(true)
        {
            System.out.println("1. Add Customer with Vehicle \n2. Generate Invoice\n3. Show Invoice\n4. Exit");
            System.out.println("Enter choice: ");
            int ch = sc.nextInt();
            switch(ch)
            {
                case 1:
                    System.out.print("Customer name: ");
                    String name = sc.next();
                    System.out.println("Enter phone number: ");
                    String phone = sc.next();
                    billingService.customerService.addCustomer(new Customer(0,name,phone));

                    System.out.println("Enter Vehicle number: ");
                    String numberPlate = sc.next();
                    System.out.println("Enter Vehicle Model: ");
                    String model = sc.next();
                    customersBasedOnNum = billingService.customerService.getCustomersBasedOnNum(phone);
                    vehicleBasedOnNum = billingService.vehicleService.getVehicleBasedOnVehicleNumber(numberPlate);

                    billingService.vehicleService.addVehicle(new Vehicle(0,numberPlate,model));
                    break;

                case 2:
                    System.out.println("Your Customer's ID is " + customersBasedOnNum.getId());
                    System.out.println("Your Customer's Vehicle ID  is " + vehicleBasedOnNum.getId());
                    System.out.println("Enter customer ID: ");
                    int cid = sc.nextInt();
                    System.out.println("Enter vehicle ID: ");
                    int vid = sc.nextInt();
                    System.out.println("Enter number of services: ");
                    int n = sc.nextInt();

                    List<Integer> sids = new ArrayList<>();
                    for(int i=0;i<n;i++)
                    {
                        System.out.println("Enter the service id: ");
                        sids.add(sc.nextInt());
                    }
                    billingService.createInvoice(cid,vid,sids);

                    billingService.showAllInvoices();
                    break;

                case 3:
                    billingService.showAllInvoices();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Not a valid choice");
                    break;
            }
        }
    }
}
