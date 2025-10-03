package page;

//import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class BasePage {

    protected static WebDriver driver;
    /*
     * Declaración de una variable de instancia 'wait' de tipo WebDriverWait.
     * Se inicializa inmediatamente con una instancia dew WebDriverWait utilizando el 'driver' estático
     * WebDriverWait se usa para poner esperas explícitas en los elementos web
     */
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    /*
        @rafael Alvarado
        cambio 19/01/2025
     * Configura el WebDriver para Chrome o cualquioer navegador  usando SeleiniumrManager (Anteriormente WebDriverManager).
     * WebDriverManager va a estar descargando y configurando automáticamente el driver del navegador
     */

    /*static{
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

    }*/

    static{
       // WebDriverManager.edgedriver().setup();
        driver = new EdgeDriver();
    }

    /*
     * Este es el constructor de BasePage que acepta un objeto WebDriver como argumento.
     */

    public BasePage(WebDriver driver){
        BasePage.driver = driver;
    }

    public static void navigateTo(String url){
        driver.get(url);
    }

    //Metodo para cerrar navegador
    public static void closeBrowser(){
        driver.quit();
    }

    public static void maximixar(){
        driver.manage().window().maximize();
    }



    // Encuentra y devuelve un WebElement en la página utilizando un locator XPath,
    // esperando a que esté presentente en el DOM
    private WebElement Find(String locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
    }

    private WebElement FindId(String locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(locator)));
    }


    //Metodo para dar click
    public void clickElement(String locator){
        Find(locator).click();//Da click en el campo
    }

    // metodo para escribir texto
    public void write(String locator, String keyToSend){
        Find(locator).clear();// limpia el campo
        Find(locator).sendKeys(keyToSend);//escribe el campo
    }

    //Metodo para seleccionar

    public void selectFromDrownByValue(String locator, String value){
        Select dropdown = new Select(Find(locator));//objeto Select para seleccionar por valor o por index
        dropdown.selectByVisibleText(value);
    }



}
