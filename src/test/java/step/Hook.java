package step;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import page.BasePage;

public class Hook extends BasePage {
    public Hook() {
        super(driver);
    }

    @After
    public void screeShot(Scenario scenario){
        if(scenario.isFailed()){
            scenario.log("Escenario Fallido");
            final byte[] screenShot=((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenShot, "image/png", "Screeshot error");
        }else {
            scenario.log("Escenario Exitoso");
            final byte[] screenShot=((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenShot, "image/png", "Screeshot caso exitoso");
        }



    }



}
