package serviceOfEntities;

import config.DbConfig;
import entity.Customer;
import entity.Vehicle;

import java.sql.*;

public class VehicleService {
    public void addVehicle(Vehicle vehicle) throws SQLException
    {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("INSERT INTO vehicles (number_plate,model) VALUES (?,?)");
        ps.setString(1,vehicle.getNumberPlate());
        ps.setString(2, vehicle.getModel());
        ps.executeUpdate();
        ps.close();
        conn.close();

        System.out.println("Vehicle added successfully!!");
    }

    public Vehicle getVehicleBasedOnVehicleNumber(String numberPlate) throws SQLException
    {
        Vehicle vehicle = new Vehicle();
        Connection conn = DbConfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(
                "SELECT * FROM vehicles WHERE number_plate = '" + numberPlate + "'");

        //fetching or getting data from customers table
        while(rs.next())
        {
            vehicle =new Vehicle(rs.getInt("id"),
                    rs.getString("number_plate"),rs.getString("model"));
        }
        return vehicle;
    }

}
