package cdm.test.pages.materiales.vi;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import cdm.test.comun.BasePage;

public class PreguntasInicialesViPage extends BasePage{

	public PreguntasInicialesViPage(WebDriver driver) {
		super(driver);
	}

	public void radiosYAceptar() {
		
		// Definir el localizador por el atributo name
		By chkAsegurado = By.cssSelector("input[type='checkbox'][name='asegurado']");
		WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(chkAsegurado));
		checkbox.click();
		//lupa aseguradora
		wait.until(ExpectedConditions.elementToBeClickable(By.name("poliza"))).click();
		//ayuda aseguradora
		WebElement botonBuscar = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.cssSelector("img[src*='X099M_ayuda.gif'][alt='Buscar']")
		));

		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", botonBuscar);
		//seleccion aseguradora
		WebElement enlaceAseguradora = wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class, 'linkTabla') and contains(text(), 'ABANCA GENERALES')]"))
		);

		JavascriptExecutor executor2 = (JavascriptExecutor) driver;
		executor2.executeScript("arguments[0].click();", enlaceAseguradora);	
		//introducir poliza
		WebElement campoPoliza = wait.until(
		    ExpectedConditions.elementToBeClickable(By.name("numeroPoliza"))
		);
		campoPoliza.clear();
		campoPoliza.sendKeys("12345prueba");
		
		
		//------Boton aceptar
		// Localizador con XPath absoluto
		By elementoXPath = By.xpath("/html/body/form/div[3]/div/div/input");

		// Esperar a que sea clickable y hacer clic
		WebElement elemento = wait.until(ExpectedConditions.elementToBeClickable(elementoXPath));
		elemento.click();
		
	}	
	
}
