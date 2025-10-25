package serviceOfEntities;

import com.mysql.cj.protocol.Resultset;
import config.DbConfig;
import entity.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    //method for adding customer
    public void addCustomer(Customer customer) throws SQLException
    {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("INSERT INTO customers (name,phone) VALUES (?,?)");
        ps.setString(1,customer.getName());
        ps.setString(2, customer.getPhone());
        ps.executeUpdate();
        ps.close();
        conn.close();

        System.out.printf("%s added successfully ",customer.getName());
    }

    //method for getting details of all customers
    public List<Customer> getAllCustomers() throws SQLException
    {
        List<Customer> list = new ArrayList<>();
        Connection conn = DbConfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select * from customers");

        //fetching or getting data from customers table
        while(rs.next())
        {
            list.add(new Customer(rs.getInt("id"),
                    rs.getString("name"),rs.getString("phone")));
        }
        return list;
    }

    public Customer getCustomersBasedOnNum(String phone) throws SQLException
    {
        Customer customer = new Customer();
        Connection conn = DbConfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select * from customers where phone = "+phone);

        //fetching or getting data from customers table
        while(rs.next())
        {
           customer =new Customer(rs.getInt("id"),
                    rs.getString("name"),rs.getString("phone"));
        }
        return customer;
    }


}
