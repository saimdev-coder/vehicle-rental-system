public abstract class Vehicle {

    private final String vehicleNo;
    private final String brand;
    private final double rentPerDay;
    private boolean available;

    public Vehicle(String vehicleNo, String brand, double rentPerDay) {
        if (vehicleNo == null || vehicleNo.isBlank()) {
            throw new IllegalArgumentException("Vehicle number must not be blank.");
        }
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand must not be blank.");
        }
        if (rentPerDay < 0) {
            throw new IllegalArgumentException("Rent per day must be zero or positive.");
        }

        this.vehicleNo = vehicleNo.trim();
        this.brand = brand.trim();
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public String getBrand() {
        return brand;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void rentVehicle() {
        if (!available) {
            throw new IllegalStateException(vehicleNo + " is already rented.");
        }
        available = false;
    }

    public void returnVehicle() {
        if (available) {
            throw new IllegalStateException(vehicleNo + " is not rented.");
        }
        available = true;
    }

    public abstract double calculateRent(int days);

    @Override
    public String toString() {
        return String.format(
                "%s - %s - ₹%.2f/day - %s",
                vehicleNo,
                brand,
                rentPerDay,
                available ? "Available" : "Rented");
    }
}
