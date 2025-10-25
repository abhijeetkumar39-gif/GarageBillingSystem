package entity;

public class Vehicle {
    int id;
    String numberPlate;
    String model;

    public Vehicle(int id,String numberPlate,String model) {
        this.id = id;
        this.numberPlate = numberPlate;
        this.model = model;
    }

    public Vehicle() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String vehicleNumber) {
        this.numberPlate = vehicleNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

//    public int getCustomerId() {
//        return customerId;
//    }
//
//    public void setCustomerId( int customerId) {
//        this.customerId = customerId;
//    }

    @Override
    public String toString() {
        return "Vehicle{" +
                ", numberPlate='" + numberPlate + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
