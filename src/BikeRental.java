public class BikeRental implements Rental{

    private Vehicle vehicle;
    private String renterName;

    public BikeRental(Vehicle vehicle, String renterName) {
        this.vehicle = vehicle;
        this.renterName = renterName;
    }

    @Override
    public void rent() {
        System.out.println("BIKE RENTAL;renter with name:" + renterName + " is using bike rental;model name: "+ vehicle.getModel() );
        printReceipt();
        if (!isSecure()) {
            System.out.println("Warning: This is NOT a secure payment method. ");
        }
    }

    @Override
    public void printReceipt() {
        System.out.println("Receipt for bike rental: vehicle model: " + vehicle.getModel() + " renter's name: " + renterName);
    }

    @Override
    public boolean isSecure() {
        return false;
    }
}
