package org.calidad.udea.ui.parabank;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {

    public static final Target REGISTER_LINK = Target.the("register link")
            .located(By.linkText("Register"));
}
