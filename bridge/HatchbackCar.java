package bridge;
//concrete abstraction
public class HatchbackCar extends Car{
    public HatchbackCar(Fuel fuel){
        super(fuel);
    }

    @Override
    public String getCarType(){
        return "compact Hatchback";
    }
}
