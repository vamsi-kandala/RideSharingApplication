package v1;

import java.util.ArrayList;
import java.util.List;

public class RideSharingAppService {
    private List<Driver> drivers=new ArrayList<>();
    private List<Passenger> passengers=new ArrayList<>();

    public void addDriver(Driver driver){
        drivers.add(driver);
    }
    public void addPassenger(Passenger passenger){
        passengers.add(passenger);
    }
    public void bookRide(Passenger passenger, double distance){
        if(drivers.isEmpty()){
            System.out.println("No drivers available  for "+passenger.getName());
            return ;
        }
        Driver assignedDriver=null;
        double minDistance=Double.MAX_VALUE;
        for(Driver driver:drivers){
            double currentDriverDistance=calcDistance(passenger.location,driver.getLocation());
            if(currentDriverDistance<minDistance){
                minDistance=currentDriverDistance;
                assignedDriver=driver;
            }
        }

        double expectedFare=calcFare(assignedDriver.getVehicle(),distance);
        System.out.println("Ride booked for "+passenger.getName() + " with driver " + assignedDriver.getName() +" for a fare of " + expectedFare);
        System.out.println("Driver "+assignedDriver.getName() +" is on the way ");
    }
    private double calcFare(Vehicle vehicle, double distance){
        if(vehicle.type.equals("Car")){
            return distance*20;
        }
        else if(vehicle.type.equals("Bike")){
            return distance*10;
        }
        else{
            return distance*8;
        }

    }
    private double calcDistance(Location one, Location two){
        double dx=one.getLatitude()-two.getLatitude();
        double dy=one.getLongitude()-two.getLongitude();
        return Math.sqrt(dx*dx+dy*dy);
    }

}
