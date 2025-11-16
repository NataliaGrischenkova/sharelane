import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class SignUPTest {

    @Test
    public void ZipCodeInputShouldGet5Digits () {
        // Открыть https://www.sharelane.com/cgi-bin/register.py
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sharelane.com/cgi-bin/register.py");
        // Ввести 12345 в поле ZipCode
        WebElement zipCode = driver.findElement(By.name("zip_code"));
        zipCode.sendKeys("12345");
        // Нажать кнопку Continue
        WebElement continueButton = driver.findElement(By.cssSelector("[value=Continue]"));
        continueButton.click();
        // Кнопка Register отображается на странице
        WebElement registerButton = driver.findElement(By.cssSelector("[value=Register]"));
        boolean registerButtonDisplayed = registerButton.isDisplayed();

        assertTrue(registerButtonDisplayed, "Страница не загружена");

        driver.quit();
    }

    @Test
    public void zipCodeInputShouldNotGet3Digits() {
        // Открыть https://www.sharelane.com/cgi-bin/register.py
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sharelane.com/cgi-bin/register.py");
        // Ввести 123 в поле ZipCode
        driver.findElement(By.name("zip_code")).sendKeys("123");
        // Нажать кнопку Continue
        driver.findElement(By.cssSelector("[value=Continue]")).click();
        // Появился текст
        String actualErrorMessage = driver.findElement(By.cssSelector("[class=error_message]")).getText();
        String expectedText = "Oops, error on page. ZIP code should have 5 digits";

        assertEquals(actualErrorMessage, expectedText, "Текст сообщения об ошибке не соответствует спецификации");

        driver.quit();
    }
}
