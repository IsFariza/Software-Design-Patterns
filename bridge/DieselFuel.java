package bridge;
//concrete implementor
public class DieselFuel implements Fuel {
    @Override
    public String getFuelType(){
        return "diesel";
    }
}
