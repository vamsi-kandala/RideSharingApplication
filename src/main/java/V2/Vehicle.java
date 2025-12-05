package V2;

abstract class Vehicle {
    protected String numberPlate;

    public String getNumberPlate() {
        return numberPlate;
    }
    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }
    public Vehicle(String numberPlate){
        this.numberPlate = numberPlate;
    }
    public abstract double getFarePerKm();

}
