package V2;

public class Client {
    public static void main(String[] args) {

// Locations
        Location loc1 = new Location(12.9141, 74.8560);
        Location loc2 = new Location(11.0168, 76.9558);
        Location loc3 = new Location(13.0827, 80.2707);
        Location loc4 = new Location(17.3850, 78.4867);
        Location loc5 = new Location(15.2993, 74.1240);

// Vehicles
        Vehicle suv = new Car("KA09XY1234");
        Vehicle sedan = new Car("TN10AB5678");
        Vehicle scooter = new Bike("MH20ZZ4321");
        Vehicle hatchback = new Car("AP31LM9876");
        Vehicle sportsBike = new Bike("GA07SP1111");

// Drivers
        Driver driver1 = new Driver("Charlie", "charlie@rideshare.com", loc4, suv);
        Driver driver2 = new Driver("Diana", "diana@rideshare.com", loc5, sedan);
        Driver driver3 = new Driver("Ethan", "ethan@rideshare.com", loc3, scooter);
        Driver driver4 = new Driver("Fiona", "fiona@rideshare.com", loc1, hatchback);
        Driver driver5 = new Driver("George", "george@rideshare.com", loc2, sportsBike);

// Passengers
        Passenger passenger1 = new Passenger("Sophia", "sophia@rideshare.com", loc4);
        Passenger passenger2 = new Passenger("Liam", "liam@rideshare.com", loc5);
        Passenger passenger3 = new Passenger("Olivia", "olivia@rideshare.com", loc2);
        Passenger passenger4 = new Passenger("Noah", "noah@rideshare.com", loc3);

        RideMatchingSystem rideMatchingSystem = new RideMatchingSystem();
        rideMatchingSystem.addDriver(driver1);
        rideMatchingSystem.addDriver(driver2);

        rideMatchingSystem.requestRide(passenger3,20,new StandardFareStrategy());

    }
}
