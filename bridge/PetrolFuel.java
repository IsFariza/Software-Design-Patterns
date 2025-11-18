package bridge;
//concrete implementor
public class PetrolFuel implements Fuel {
    @Override
    public String getFuelType(){
        return "petrol";
    }
}
