package v1;

public class Passenger {
    private String name;
    Location location;

    public Passenger(String name, Location location) {
        this.name = name;
        this.location = location;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
