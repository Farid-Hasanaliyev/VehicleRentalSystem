public class Main {
    public static void main(String[] args) {
        Vehicle audi = new Vehicle("1","audi");
        Vehicle dugatti = new Vehicle("2", "dugatti");

        Rental carRental = new CarRental(audi,"Mr johnson");
        Rental bikeRental = new BikeRental(dugatti,"Ms simpson");

        RentalProcessor processor = new RentalProcessor();

        processor.processRental(carRental);
        processor.processRental(bikeRental);

    }
}
