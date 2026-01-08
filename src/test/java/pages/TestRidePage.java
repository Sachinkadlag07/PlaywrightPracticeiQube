package pages;

import com.microsoft.playwright.Page;

public class TestRidePage {
    private final Page page;

    public TestRidePage(Page page) {
        this.page = page;
    }

    public void navigateToTestRide() {
        page.navigate("https://www.tvsmotor.com/electric-scooters/tvs-iqube");
        page.click("text=Test Ride");
    }

    public void fillTestRideForm(String name, String mobile, String city) {
        page.fill("input[name='name']", name);
        page.fill("input[name='mobile']", mobile);
        page.fill("input[name='city']", city);
        // Add other fields as required
    }

    public void submitForm() {
        page.click("button[type='submit']");
    }

    public boolean isSuccessMessageVisible() {
        return page.isVisible("text=Thank you for booking a test ride");
    }
}

