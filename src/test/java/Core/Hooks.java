package Core;

import Utilitty.Driverfactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void openbrowser()
    {
        Driverfactory.initializebrowser("chrome");
    }
    @After
    public void closebrowser()
    {
        Driverfactory.driver.close();
    }
}
