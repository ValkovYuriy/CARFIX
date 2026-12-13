package yuriy.dev.carfixbackend.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class QA_Practice_7 {
    public static void main(String[] args) throws InterruptedException {
        var driv = new ChromeDriver();
        String url = "https://ya.ru";
        driv.get(url);
        String text = "//*[@id=\"text\"]";
        driv.findElement(By.xpath(text))
                .sendKeys("Java", Keys.ENTER);
/*
        String shit = "//*[@id=\"DistributionSplashscreenWhiteChromeRadiobox__svac51bhzv5seoenf2c6-Vd2xhBb\"]/div/div/div[2]/div/div/div/div";
        WebElement dialog = driv.findElement(By.xpath(shit));
        Wait<WebDriver> wait = new WebDriverWait(driv, Duration.ofSeconds(2));
        wait.until(d -> dialog.isDisplayed());
        dialog.sendKeys(Keys.ESCAPE);
*/
        Thread.sleep(Duration.ofSeconds(2));
        driv.findElement(By.xpath("/html/body/main/div[2]/div/div/div[2]/div/div/div"))
                .sendKeys(Keys.ESCAPE);
        driv.manage().window().maximize();
        WebElement search = driv.findElement(By.id("search-result"));
        search.findElements(By.cssSelector("li.serp-item.serp-item_card"))
                .forEach(e -> {
                    try {
                        System.out.println(e.findElement(By.className("OrganicTitleContentSpan"))
                                .getText());
                    } catch (Exception ignored) {
                    }
                });
        Thread.sleep(Duration.ofSeconds(30));
        driv.quit();
    }
}
