package FacadeImplementation;

import FacadeImplementation.ConcreteFacades.HeatingSystem;
import FacadeImplementation.ConcreteFacades.LightningSystem;
import FacadeImplementation.ConcreteFacades.SecuritySystem;
import HandBook.HandBook;
import StrategyImplementation.HomeModeStrategy;

public class HomeManagerFacade {
    private HandBook handBook;
    private LightningSystem lights;
    private HeatingSystem heating;
    private SecuritySystem security;

    public HomeManagerFacade(){
        this.handBook = new HandBook();
        this.lights = new LightningSystem(handBook);
        this.heating = new HeatingSystem(handBook);
        this.security = new SecuritySystem(handBook);
    }

    public void activateMode(HomeModeStrategy mode){
        mode.activate(lights, heating, security);
    }

    public void showStatus(){
        System.out.println(lights.getStatus());
        System.out.println(heating.getStatus());
        System.out.println(security.getStatus());
    }
}