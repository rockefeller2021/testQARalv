package page;

import org.openqa.selenium.WebDriver;

public class FiltroProducto extends BasePage {

    private String iconoFiltro= "//*[@id=\"header_container\"]/div[2]/div/span/select";

    public FiltroProducto() {
        super(driver);
    }

    public void clickIconoFiltro(){
        clickElement(iconoFiltro);
    }

    public void selecionFiltro(String seccion){

        selectFromDrownByValue(iconoFiltro,seccion);

    }




}
