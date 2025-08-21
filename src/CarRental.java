public class CarRental implements Rental{

    private Vehicle vehicle;
    private String renterName;

    public CarRental(Vehicle vehicle,String renterName) {
        this.vehicle = vehicle;
        this.renterName = renterName;
    }

    @Override
    public void rent() {
        System.out.println("CAR RENTAL;renter with name:" + renterName + " is using car rental;model name: "+ vehicle.getModel() );
        printReceipt();
        if (isSecure()) {
            System.out.println("This is a secure payment method. ");
        }
    }

    @Override
    public void printReceipt() {
        System.out.println("Receipt for car rental: vehicle model: " + vehicle.getModel() + " renter's name: " + renterName);
    }

    @Override
    public boolean isSecure() {
        return true;
    }
}
