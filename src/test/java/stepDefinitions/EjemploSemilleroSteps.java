package stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;
import task.*;
import userinterfaces.MapObjectInicio;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.waits.WaitUntil.the;

public class EjemploSemilleroSteps
{
    @Managed(driver="chrome")
    //CREAR VARIABLES DE NAVEGADOR Y ACTOR
    private WebDriver driver;
    private Actor actor=Actor.named("Global");
    private MapObjectInicio homePage=new MapObjectInicio();


    public EjemploSemilleroSteps() {
    }

    @Before
    public void setTheStage(){
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que un inversionista accede a la web")
    public void que_un_inversionista_accede_a_la_web() {
        OnStage.theActorCalled("Inversionista")
                .wasAbleTo(Open.browserOn(homePage));
    }




    @Cuando("^el agrega (.*),(.*),(.*) de usuario$")
    public void elagrega(String correo,String Telefono,String Contraseña)
    {
        actor.wasAbleTo(PagObjetFormularioInversionista.AgregarNuevoinversionista(correo,Telefono,Contraseña));

    }

    @Entonces("el se registra correctamente")
    public void el_se_registra_correctamente() {
        // Aquí luego puedes validar mensaje, redirección, etc.

       // actor.should(seeThat(the(""),isPresent()));
        // Por ahora lo dejamos vacío
    }
}


