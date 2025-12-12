package V2;

import java.util.ArrayList;
import java.util.List;

public class RideMatchingSystem {
    private List<Driver> availableDrivers=new ArrayList<Driver>();
    public void addDriver(Driver driver){
        availableDrivers.add(driver);
    }

    public void requestRide(Passenger passenger,double distance,FareStrategy fareStrategy){
        if(availableDrivers.isEmpty()){
            passenger.notify("No drivers available");
            return;
        }
        Driver nearestDriver=findNearestDriver(passenger.getLocation());
        availableDrivers.remove(nearestDriver);
        Ride ride=new Ride(passenger,nearestDriver,distance,fareStrategy);
        ride.calculateFare();

        passenger.notify("Ride Scheduled with fare : "+ride.getFare());
        nearestDriver.notify("You have a new ride request for "+ ride.getFare());

        ride.updateStatus(RideStatus.ONGOING);
        ride.updateStatus(RideStatus.COMPLETED);
        availableDrivers.add(nearestDriver);
        return;

    }
    private Driver findNearestDriver(Location passengerLocation){
        Driver assignedDriver=null;
        double minDistance=Double.MAX_VALUE;
        for(Driver driver:availableDrivers){
            double distance=driver.getLocation().calcDistance(passengerLocation);
            if(distance<minDistance){
                minDistance=distance;
                assignedDriver=driver;
            }
        }
        return assignedDriver;
    }

}
