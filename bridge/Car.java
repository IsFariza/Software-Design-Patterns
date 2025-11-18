package bridge;

//abstraction
public abstract class Car {
    protected Fuel fuel;

    public Car(Fuel fuel){
        this.fuel=fuel;
    }
    public abstract String getCarType();

    public String getFuelType(){
        return fuel.getFuelType();
    }

    @Override
    public String toString(){
        return "You are driving " + getCarType() + " that uses " + getFuelType();
    }
}