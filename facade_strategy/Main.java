import FacadeImplementation.HomeManagerFacade;
import StrategyImplementation.HomeModeStrategy;
import StrategyImplementation.HomeModes.DayMode;
import StrategyImplementation.HomeModes.NightMode;

public class Main {
    public static void main(String[] args){
        HomeManagerFacade homeManager = new HomeManagerFacade();
        HomeModeStrategy dayMode = new DayMode();
        HomeModeStrategy nightMode = new NightMode();
        homeManager.activateMode(dayMode);
        homeManager.showStatus();
        homeManager.activateMode(nightMode);
        homeManager.showStatus();
    }
}