package bridge;


public class CarConstructor {
    public static Car buildCar(){
        Fuel fuel;
        if(InputHandler.askFuel().equals("petrol")) {
            fuel = new PetrolFuel();
        }
        else fuel = new DieselFuel();

        if(InputHandler.askCar().equals("sedan")) {
            return new SedanCar(fuel);
        }
        return new HatchbackCar(fuel);
    }
}

