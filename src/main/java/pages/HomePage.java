package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private By enrollButton = By.cssSelector("body > div.landing-page > div.banners > div.container-fluid > div > div.col-12.col-md-6.col-xl-5.order-md-0.new-training.justify-content-sm-center > div.row.align-items-center > div.col.col-sm-6.col-md-7 > a");
    private By gitLearning = By.xpath("//div[@class='category__name-and-learn' and contains(text(),'Git')]");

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
