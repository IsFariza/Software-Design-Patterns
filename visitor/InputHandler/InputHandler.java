package InputHandler;

import Element.SmartDevice;

import java.util.Scanner;

public class InputHandler {
    private Scanner scanner = new Scanner(System.in);

    public boolean askPowerSwitch(SmartDevice device){
        System.out.println("Turn on the "+ device.getDeviceName() + "? (1 - 'yes', 2- 'no')");
        int ans = scanner.nextInt();
        return ans == 1;
    }

    public int getDimPercentage(){
        System.out.println("Enter light dim percentage (0-100):");
        return scanner.nextInt();
    }
    public int getHeatTemperature(){
        System.out.println("Enter heater temperature (in C): ");
        return scanner.nextInt();
    }
    public String getChannelName(){
        System.out.println("Choose number of preferred channel: ");
        System.out.println("1. News \n" +
                "2. Cooking Show \n" +
                "3. Sports \n" +
                "4. Disney \n" +
                "5. Movies \n");
        int channelNumber = scanner.nextInt();
        if(channelNumber==1) return "News";
        else if(channelNumber==2) return "Cooking Show";
        else if(channelNumber==3) return "Sports";
        else if(channelNumber==4) return "Disney";
        else if(channelNumber==5) return "Movies";
        else return "No such channel. Please try again and choose number [1-5]";
    }
}
