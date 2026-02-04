package userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.DefaultUrl;

@DefaultUrl("https://staging.fortesza.com/register")
public class MapObjectInicio extends PageObject {


    public static final Target btnPaul =Target.the("BOTTON alerts").located(By.xpath("//header/div[1]/div[2]/ul[1]/li[1]/span[1]/i[1]"));
    public static final Target btnLogout =Target.the("BOTTON btnClic1").located(By.xpath("//a[contains(text(),'Logout')]"));


    public static final Target CampoCorreo =Target.the("texto").located(By.xpath("//*[@id='input-email-register']"));
    public static final Target CampoTelefono =Target.the("texto").located(By.xpath("//*[@name='phone']"));
    public static final Target CampoContraseña =Target.the("texto").located(By.xpath("//*[@id='input-password-register']"));
    public static final Target CheckTerminosyCondiciones =Target.the("texto").located(By.xpath("//*[@id='check-terms-and-conditions-input']"));











}
