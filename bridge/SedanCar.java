package bridge;
//concrete abstraction
public class SedanCar extends Car{
    public SedanCar(Fuel fuel){
        super(fuel);
    }
    @Override
    public String getCarType(){
        return "comfortable Sedan";
    }
}
