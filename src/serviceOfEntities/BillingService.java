package serviceOfEntities;

import entity.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingService {
    public CustomerService customerService = new CustomerService();
    public InvoiceService invoiceService = new InvoiceService();
    public VehicleService vehicleService = new VehicleService();

    //method for creating an invoice of an individual customer
    public void createInvoice(int customerId,int vehicleId, List<Integer> serviceIds) throws SQLException
    {
        String sids = "";
        for(int serviceId : serviceIds)
        {
            sids=sids+serviceId;
        }
        invoiceService.addInvoices(new Invoice(0,customerId,vehicleId,Integer.parseInt(sids)));
        System.out.println("Invoice generated successfully....");
    }

   //method for showing all invoices
   public void showAllInvoices() throws SQLException
   {
       List<Invoice> invoices = invoiceService.getAllInvoices();
       for(Invoice invoice : invoices)
       {
           System.out.println(invoice);
       }
   }
}
