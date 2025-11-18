package bridge;

public class Main {
    public static void main(String[] args){
        Car car = CarConstructor.buildCar();
        System.out.println(car);
    }
}
