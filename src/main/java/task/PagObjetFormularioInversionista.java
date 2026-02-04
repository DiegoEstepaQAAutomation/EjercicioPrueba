package task;

import iteracciones.TiempoEspera;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static userinterfaces.MapObjectInicio.*;

public class PagObjetFormularioInversionista implements Task {

    private static String correo;
    private static String Telefono;
    private static String Contraseña;

    public PagObjetFormularioInversionista(String nickName, String OtherId, String driverLicense, String licenseExpiry,
                                           String ssnNumber, String sinNumber, String dateBirth, String militaryService) {

        this.correo=nickName;
        this.Telefono =OtherId;
        this.Contraseña =driverLicense;

    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(

                TiempoEspera.unMomento(4),
                Enter.theValue(correo).into(CampoCorreo),
                Enter.theValue(Telefono).into(CampoTelefono),
                Enter.theValue(Telefono).into(CampoContraseña),
                TiempoEspera.unMomento(4),
                Click.on(CheckTerminosyCondiciones),
                TiempoEspera.unMomento(6));

}

    public static PagObjetFormularioInversionista AgregarNuevoinversionista(String correo, String Telefono, String Contraseña) {
        return instrumented(PagObjetFormularioInversionista.class,correo,Telefono,Contraseña);


    }
}

