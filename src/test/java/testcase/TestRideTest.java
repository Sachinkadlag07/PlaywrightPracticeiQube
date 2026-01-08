package testcase;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TestRidePage;
import utilities.ConfigReader;

public class TestRideTest extends BaseTest {
    private TestRidePage testRidePage;

    @Test
    public void testBookTestRide() {
        logger.info("Starting Test Ride booking test");
        test = extent.createTest("Test Ride Booking");
        testRidePage = new TestRidePage(page);
        testRidePage.navigateToTestRide();
        logger.info("Navigated to Test Ride page");
        test.info("Navigated to Test Ride page");
        String name = ConfigReader.get("username");
        String mobile = "9876543210";
        String city = "Bengaluru";
        testRidePage.fillTestRideForm(name, mobile, city);
        logger.info("Filled Test Ride form");
        test.info("Filled Test Ride form");
        testRidePage.submitForm();
        logger.info("Submitted Test Ride form");
        test.info("Submitted Test Ride form");
        boolean success = testRidePage.isSuccessMessageVisible();
        Assert.assertTrue(success, "Test Ride booking confirmation not visible.");
        test.pass("Test Ride booking confirmation visible");
    }
}
