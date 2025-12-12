package V2;

public class Passenger  extends User {

    public Passenger(String name, String email, Location location) {
        super(name, email, location);
    }
    public void notify(String message){
        System.out.println("Passenger: "+message);
    }
}
