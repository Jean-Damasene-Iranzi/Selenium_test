package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private By enrollButton = By.linkText("Enroll\n" +
            "                                Yourself");
    private By gitLearning = By.linkText("Git");

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public GitResourcePage clickGitResource(){
        driver.findElement(gitLearning).click();
        return new  GitResourcePage(driver);
    }

    public EnrollPage clickEnrollButton(){
        driver.findElement(enrollButton).click();
        return new EnrollPage(driver);
    }
}
