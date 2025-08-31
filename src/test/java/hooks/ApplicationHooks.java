package hooks;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class ApplicationHooks extends BaseTest {

    @Before
    public void setUp() {
    	launchBrowser();
    }

    @After
    public void tearDown() {
    	closeBrowser();
    }
}
