package Alerts;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.GitResourcePage;

import static org.testng.Assert.assertEquals;

public class GitAlertTests extends BaseTests {

    @Test
    public void gitAlertSuccessful(){
       GitResourcePage gitResourcePage = homePage.clickGitResource();
       String text = gitResourcePage.getGitResourceText();
        assertEquals(text, "Git Tutorial", "Git resource not found");
//      var gitResourcePage = homePage.clickGitResource();
//      assertEquals(gitResourcePage.getGitResourceText(),"Git Tutorial","Git resource not found");
    }
}
