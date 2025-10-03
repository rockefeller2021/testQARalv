package page;

import org.openqa.selenium.WebDriver;

public class CarritoCompra extends BasePage {
    public CarritoCompra() {
        super(driver);
    }

    private String btnSeleccion = "//*[@id=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]";
    private String carrito = "//*[@id=\"shopping_cart_container\"]/a";
    private String regresarComp = "//*[@id=\"continue-shopping\"]";
    private String secondProduct = "//*[@id=\"add-to-cart-sauce-labs-bike-light\"]";

    private String btnBorrar = "//*[@id=\"remove-test.allthethings()-t-shirt-(red)\"]";
    private String btnRegresar = "//*[@id=\"shopping_cart_container\"]";
    private String nombre = "//*[@id=\"first-name\"]";
    private String apellido =  "//*[@id=\"last-name\"]";
    private String codigo = "//*[@id=\"postal-code\"]";
    private String btnRegistro = "//*[@id=\"checkout\"]";
    private String btnConiuar = "//*[@id=\"continue\"]";
    private String btnFinalizar = "//*[@id=\"finish\"]";




    public void seleccioProducto(){
        clickElement(btnSeleccion);
    }

    public void envioCarrito(){
        clickElement(carrito);
    }

    public void regresarCompra(){
        clickElement(regresarComp);
    }

    public void secondProduct(){
        clickElement(secondProduct);
    }

    public void borroProducto(){
        clickElement(btnBorrar);

    }

    public void regresoCompra(){
        clickElement(btnRegresar);
    }

    //REGISTRO

    public void btnRegistro(){
        clickElement(btnRegistro);
    }

    public void escribirNombre(String nombreE){
        write(nombre, nombreE);
    }

    public void escribirApellido(String apellidoE){
        write(apellido, apellidoE);
    }

   public void escribirCodigo(String codigoE){
        write(codigo, codigoE);
    }

    public void clcickBtnContinuar(){
        clickElement(btnConiuar);
    }


    public void finalizarCompra(){
        clickElement(btnFinalizar);
    }





}
