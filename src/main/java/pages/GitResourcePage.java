package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GitResourcePage {
    private WebDriver driver;
    private By gitTextAlert = By.cssSelector("body > div.container-fluid > div > div > div.col.flex-grow-1.article-body__content > section.article-meta-data > div.article-meta-data__title-and-statistics > h1");

    public GitResourcePage(WebDriver driver){
        this.driver = driver;
    }

    public String getGitResourceText(){
        return driver.findElement(gitTextAlert).getText();
    }

}
