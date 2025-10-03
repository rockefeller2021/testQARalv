package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import page.BasePage;

@RunWith(Cucumber.class)
@CucumberOptions(plugin = {"html:target/cucumber/cucumber-report.html",
        "json:target/cucumber/cucumber.json"},
        stepNotifications = true,
        features = "src/test/resources/features",
        glue = "step")
public class TestRunner {


    @BeforeClass
    public static void maximizaPantalla(){
        BasePage.maximixar();
    }
    //Metodo instanciado para cerrar el navegador
    @AfterClass
    public static void  cleanDriver(){
        BasePage.closeBrowser();
    }



}
