package base;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.*;
import com.microsoft.playwright.*;
import org.apache.log4j.Logger;
import org.testng.annotations.*;
import utilities.ConfigReader;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected Logger logger = Logger.getLogger(BaseTest.class);
    protected ExtentReports extent;
    protected ExtentTest test;
    protected ExtentHtmlReporter htmlReporter;

    @BeforeClass
    public void setUp() {
        String browserType = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        playwright = Playwright.create();
        if (browserType.equalsIgnoreCase("chromium")) {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
        } else if (browserType.equalsIgnoreCase("firefox")) {
            browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(headless));
        } else if (browserType.equalsIgnoreCase("webkit")) {
            browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(headless));
        } else {
            throw new RuntimeException("Unsupported browser type: " + browserType);
        }
        page = browser.newPage();
        logger.info("Browser launched: " + browserType);

        htmlReporter = new ExtentHtmlReporter("report/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        test = extent.createTest(this.getClass().getSimpleName());
        logger.info("Extent Report initialized.");
    }

    @AfterClass
    public void tearDown() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
        if (extent != null) extent.flush();
        logger.info("Browser and Playwright closed.");
        logger.info("Extent Report flushed.");
    }

    @AfterMethod
    public void captureScreenshotOnFailure(org.testng.ITestResult result) {
        if (result.getStatus() == org.testng.ITestResult.FAILURE) {
            try {
                String screenshotPath = "screenshot/" + result.getName() + "_" + System.currentTimeMillis() + ".png";
                page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get(screenshotPath)));
                test.fail("Test failed. Screenshot attached.").addScreenCaptureFromPath(screenshotPath);
                logger.error("Screenshot captured: " + screenshotPath);
            } catch (Exception e) {
                logger.error("Failed to capture screenshot: " + e.getMessage());
            }
        }
    }
}
