package v1;

public class Client {
    public static void main(String[] args) {

        Location loc1 = new Location(12.9716, 77.5946);
        Location loc2 = new Location(12.9352, 77.6245);
        Location loc3 = new Location(13.0352, 77.6175);

        Vehicle car=new Vehicle("Ap301728","Car");
        Vehicle bike = new Vehicle("XY987Z", "Bike");

        Driver driver1=new Driver("Vikram",loc1,car);
        Driver driver2=new Driver("Karthik",loc2,bike);

        Passenger passenger1 = new Passenger("John", loc1);
        Passenger passenger2 = new Passenger("Rahul", loc2);

        RideSharingAppService app=new RideSharingAppService();
        app.addDriver(driver1);
        app.addDriver(driver2);
        app.addPassenger(passenger1);
        app.addPassenger(passenger2);

        app.bookRide(passenger1,20);
        app.bookRide(passenger2,10);
        


    }
}
