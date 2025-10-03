package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

public class DemoQaPrincipal extends BasePage {

    private String userElement = "//*[@id=\"user-name\"]";
    private String passwordElement = "//*[@id=\"password\"]";
    private String btnLoggin = "//*[@id=\"login-button\"]";



    public DemoQaPrincipal() {
        super(driver);
    }

    public void navigateToPage(){
        try {
            navigateTo("https://www.saucedemo.com/");
        }catch (WebDriverException e){
            e.printStackTrace();
            throw new WebDriverException("Pagina no encontrada o mal digitada");

        }



    }

    public void accesarUser(String user){
        write(userElement,user);

    }

    public void password(String password){
        write(passwordElement,password);

    }

    public void ingresar(){
        clickElement(btnLoggin);
    }






}
