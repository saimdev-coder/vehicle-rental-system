class Bike extends Vehicle {

    public Bike(String vehicleNo, String brand, double rentPerDay) {
        super(vehicleNo, brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}