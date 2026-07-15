class Car extends Vehicle {

    public Car(String vehicleNo, String brand, double rentPerDay) {
        super(vehicleNo, brand, rentPerDay);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}