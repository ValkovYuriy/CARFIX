package yuriy.dev.carfixbackend.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SeleniumCreateOrderTest {
    public static void main(String[] args) throws InterruptedException, SQLException {
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/carfix",
                "postgres", "postgres");
        Statement st = con.createStatement();
        st.executeUpdate("""
                delete
                from "order"
                where user_id = '80768dbd-6172-4f5e-bb77-a86d8ed6ccc3';
                """);
        var driver = new EdgeDriver();
        try {
            String url = "http://localhost/login";
            driver.get(url);
            String user = "autotest@mail.ru";
            driver.findElement(By.id("email"))
                    .sendKeys(user);
            driver.findElement(By.id("password"))
                    .sendKeys(user);
            String login = "/html/body/app-root/app-login/section/div/div/div/div/div/div[2]/div/form/div[3]/button";
            driver.findElement(By.xpath(login))
                    .click();
            driver.manage().window().fullscreen();
            Thread.sleep(1000);
            String regForService = "http://localhost/registration-for-service";
            driver.get(regForService);
            driver.manage().window().fullscreen();
            String next = "/html/body/app-root/app-registration-for-service/main/div/div[2]/button[1]";
            driver.findElement(By.xpath(next))
                    .click();
            Thread.sleep(200);
            String vinNumber = "1HGCM82633A123456";
            driver.findElement(By.id("vin"))
                    .sendKeys(vinNumber);
            driver.findElement(By.id("gos"))
                    .click();
            String next2 = "/html/body/app-root/app-registration-for-service/main/div/div[2]/button[2]";
            driver.findElement(By.xpath(next2))
                    .click();
            Thread.sleep(200);
            String descr = "Description for auto test Description for auto test Description for auto test Description for auto test";
            driver.findElement(By.xpath("//*[@id=\"description\"]"))
                    .sendKeys(descr);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));
            WebElement container = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//select[@id='service']/ancestor::div[contains(@class,'choices')][1]")));

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});", container);
            container.click();

            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//select[@id='service']/following-sibling::input[contains(@class,'choices__input--cloned')]")));

            input.sendKeys(Keys.ENTER, Keys.ENTER, Keys.ENTER, Keys.ENTER, Keys.ENTER, Keys.ENTER, Keys.ENTER);

            WebElement inputt = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[formcontrolname='date']")));

            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM.dd.yyyy");
            String date = LocalDate.now().plusDays(1).format(dtf);

            inputt.click();
            inputt.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE); // на Mac: Keys.COMMAND
            inputt.sendKeys(date);
            inputt.sendKeys(Keys.TAB);

            WebElement time = driver.findElement(By.xpath("//*[@id=\"serv\"]/div[3]/div/form/mat-form-field[2]/div[1]/div[2]/div[2]/mat-timepicker-toggle/button/span[3]"));
            time.click();
            Thread.sleep(200);
            WebElement option = driver.findElement(By.xpath("//*[@id=\"mat-option-0\"]"));
            wait.until(d -> option.isDisplayed());
            option.click();

            driver.findElement(By.xpath("//*[@id=\"serv\"]/div[4]/label/input"))
                    .click();
            driver.findElement(By.xpath("/html/body/app-root/app-registration-for-service/main/div/div[2]/button[2]"))
                    .click();
            driver.get("http://localhost/lk");
/*
            driver.findElement(By.cssSelector("#sidebarCollapse > i::before"))
                    .click();
*/
            Thread.sleep(200);
            driver.findElement(By.xpath("//*[@id=\"sidebar\"]/ul/li[3]/a"))
                    .click();
            driver.manage().window().fullscreen();
            Thread.sleep(400);
            driver.findElement(By.xpath("//*[@id=\"customer-list\"]/tr/td[5]/button"))
                    .click();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            Thread.sleep(Duration.ofSeconds(50));
        }
        driver.quit();
    }
}