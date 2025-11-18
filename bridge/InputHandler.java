package bridge;

import java.util.Scanner;

public class InputHandler {
    static Scanner sc = new Scanner(System.in);

    public static String askCar(){
        System.out.println("Choose a car type: " +
                            "\n - Sedan " +
                            "\n - Hatchback");
        return sc.nextLine().toLowerCase();
    }
    public static String askFuel(){
        System.out.println("Choose a fuel type: " +
                            "\n - Petrol" +
                            "\n - Diesel");
        return sc.nextLine().toLowerCase();
    }


}

