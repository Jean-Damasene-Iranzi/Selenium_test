package enrollement;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.EnrollPage;

public class EnrollmentTests extends BaseTests {

    @Test
    public void testSuccessfulEnrollment(){
        EnrollPage enrollPage = homePage.clickEnrollButton();
    }
}
