package org.calidad.udea.ui.saucedemo;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OverviewPage {

    public static final Target SUBTOTAL =
            Target.the("subtotal label").located(By.className("summary_subtotal_label"));

    public static final Target TAX =
            Target.the("tax label").located(By.className("summary_tax_label"));

    public static final Target TOTAL =
            Target.the("total label").located(By.className("summary_total_label"));

    public static final Target FINISH_BUTTON =
            Target.the("finish button").located(By.id("finish"));
}
