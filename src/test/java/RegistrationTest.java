import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class RegistrationTest {

    @Test
    public void registrationSucceedsWithValidInputs() {
        // Открыть https://www.sharelane.com/cgi-bin/register.py?page=1&zip_code=11111
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.sharelane.com/cgi-bin/register.py?page=1&zip_code=11111");
        // Заполнить поля формы регистрации
        driver.findElement(By.name("first_name")).sendKeys("Ivan");
        driver.findElement(By.name("last_name")).sendKeys("Ivanov");
        driver.findElement(By.name("email")).sendKeys("ivan.ivanov@gmail.com");
        driver.findElement(By.name("password1")).sendKeys("Test12345");
        driver.findElement(By.name("password2")).sendKeys("Test12345");
        // Нажать кнопку Register
        driver.findElement(By.cssSelector("[value=Register]")).click();
        // Появляется сообщение об успешной регистрации
        String actualText = driver.findElement(By.className("confirmation_message")).getText();
        String expectedText = "Account is created!";

        assertEquals(actualText, expectedText, "Oops, error on page");

        driver.quit();
    }
}
