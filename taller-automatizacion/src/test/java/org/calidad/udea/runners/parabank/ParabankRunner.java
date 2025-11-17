package org.calidad.udea.runners.parabank;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/parabank",
        glue = "org.calidad.udea.tests.parabank",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class ParabankRunner {
}
