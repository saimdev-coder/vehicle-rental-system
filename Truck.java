class Truck extends Vehicle {

    public Truck(String vehicleNo, String brand, double rentPerDay) {
        super(vehicleNo, brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        return (getRentPerDay() * days) + 1000;
    }
}