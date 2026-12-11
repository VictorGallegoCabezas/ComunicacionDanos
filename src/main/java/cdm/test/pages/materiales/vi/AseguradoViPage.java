package cdm.test.pages.materiales.vi;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import cdm.test.comun.BasePage;

public class AseguradoViPage extends BasePage {

    public AseguradoViPage(WebDriver driver) {
        super(driver);
    }

    public void rellenarYEnviarFormulario() {
    	
    	//lupa nif
    	wait.until(ExpectedConditions.elementToBeClickable(By.id("participe"))).click();
    	//seleccion
    	WebElement enlaceInterlocutor = wait.until(
		    ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//a[contains(@class, 'linkTabla') and contains(text(), '88888888Y')]")
		    )
		);

		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", enlaceInterlocutor);
    	//seleccion calle
		WebElement enlaceDireccion = wait.until(
		    ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//a[contains(@class, 'linkTabla') and contains(text(), 'AVDA ENTZIA')]")
		    )
		);

		JavascriptExecutor executor2 = (JavascriptExecutor) driver;
		executor2.executeScript("arguments[0].click();", enlaceDireccion);
    	
        // Botón Aceptar
        By btnAceptar = By.cssSelector("input.frenteBoton[value='Aceptar']");
        hacerClicRobusto(btnAceptar);
    }    

    
    /**
     * Realiza un clic tolerante a fallos de visibilidad y animaciones.
     */
    private void hacerClicRobusto(By locator) {
        WebDriverWait esperaRobusta = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        WebElement elemento = esperaRobusta.until(ExpectedConditions.presenceOfElementLocated(locator));
        
        try {
            esperaRobusta.until(ExpectedConditions.elementToBeClickable(elemento)).click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", elemento);
        }
    }
}