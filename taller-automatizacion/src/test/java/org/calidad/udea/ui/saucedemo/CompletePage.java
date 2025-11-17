package org.calidad.udea.ui.saucedemo;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CompletePage {

    public static final Target MESSAGE =
            Target.the("confirmation message").located(By.className("complete-header"));
}
