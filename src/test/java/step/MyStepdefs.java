package step;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.CarritoCompra;
import page.DemoQaPrincipal;
import page.FiltroProducto;

public class MyStepdefs{

    DemoQaPrincipal principal = new  DemoQaPrincipal();
    FiltroProducto filtro = new FiltroProducto();
    CarritoCompra car = new CarritoCompra();



    @Given("I navigate to www.saucedemo.com")
    public void navegar_demo() {
        principal.navigateToPage();
    }


    @When("^Me logeo con (.+)$")
    public void meLogeoConUser(String user) throws InterruptedException {
        principal.accesarUser(user);
        Thread.sleep(1000);
    }


    @And("^ingreso (.+)$")
    public void ingresoPassword(String password) throws InterruptedException {
        principal.password(password);
        Thread.sleep(1000);
    }

    @Then("doy click en el boton e ingreso")
    public void doyClickEnElBotonEIngreso() throws InterruptedException {
        principal.ingresar();
        Thread.sleep(1000);
    }


    @When("doy click en el icono de filtro")
    public void doyClickEnElIconoDeFiltro() throws InterruptedException {
        filtro.clickIconoFiltro();
        Thread.sleep(1000);
    }



    @And("^realizo filtro tomado cada elemento de la (.+)$")
    public void realizoFiltroTomadoCadaElementoDeLaSeccion(String seccion) throws InterruptedException {
        filtro.selecionFiltro(seccion);
        Thread.sleep(1000);
    }

    @When("yo doy click en producto")
    public void yoDoyClickEnProducto() throws InterruptedException {
        car.seleccioProducto();
        Thread.sleep(1000);
    }

    @And("lo envio al carrito de compra")
    public void loEnvioAlCarritoDeCompra() throws InterruptedException {
        car.envioCarrito();
        Thread.sleep(1000);
    }


    @Then("selecciono boton regresar a compra")
    public void seleccionoBotonRegresarACompra() throws InterruptedException {
        car.regresarCompra();
        Thread.sleep(1000);
    }

    @And("selecciono otro producto")
    public void seleccionoOtroProducto() throws InterruptedException {
        car.secondProduct();
        Thread.sleep(1000);
    }

    @And("reviso carrito")
    public void revisoCarrito() throws InterruptedException {
        car.envioCarrito();
        Thread.sleep(1000);
    }


    @When("en el carrito de compra selecciono boton remove")
    public void enElCarritoDeCompraSeleccionoBotonRemove() throws InterruptedException {
        car.borroProducto();
        Thread.sleep(1000);
    }


    @And("regreso al carrito")
    public void regresoAlCarrito() throws InterruptedException {
        car.regresarCompra();
        Thread.sleep(1000);
    }

    @Then("selecciono un nuevo producto")
    public void seleccionoUnNuevoProducto() throws InterruptedException {
        car.seleccioProducto();
        Thread.sleep(1000);
    }

    @And("reviso nuevamente carrito")
    public void revisoNuevamenteCarrito() throws InterruptedException {
        car.regresoCompra();
        Thread.sleep(1000);
    }


    @When("en el carrito selecciono boton resgiter")
    public void enElCarritoSeleccionoBotonResgiter() throws InterruptedException {
        car.btnRegistro();
        Thread.sleep(1000);
    }


   @And("^ingres mi (.+) mi (.+) y mi (.+)$")
    public void ingresMiNombreMiApellidoYMiCodigo(String nombre, String apellido, String codigo) throws InterruptedException {
        car.escribirNombre(nombre);
        car.escribirApellido(apellido);
        car.escribirCodigo(codigo);
       Thread.sleep(1000);

   }


    @Then("selecciono botoncontinuar")
    public void seleccionoBtnContinuar() throws InterruptedException {
        car.clcickBtnContinuar();
        Thread.sleep(1000);
    }


    @And("finalizo la compra")
    public void finalizoLaCompra() {
        car.finalizarCompra();
    }
}
