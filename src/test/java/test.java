import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class Test {
    public static void main(String[] args) {

        // Set path to your ChromeDriver
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        // Launch browser
        WebDriver driver = new ChromeDriver();

        try {
            // Open website
            driver.get("https://www.google.com");

            // Get page title
            String title = driver.getTitle();
            System.out.println("Page Title: " + title);

            // Simple validation
            if (title.contains("Google")) {
                System.out.println("Test Passed");
            } else {
                System.out.println("Test Failed");
            }

        } finally {
            // Close browser
            driver.quit();
        }
    }
}