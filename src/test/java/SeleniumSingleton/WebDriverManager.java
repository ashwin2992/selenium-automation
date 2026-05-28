package SeleniumSingleton;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager {

    // 1. Private volatile instance for thread safety [2]
    private static volatile WebDriverManager instance;

    // 2. ThreadLocal to maintain a separate driver for each thread [4]
    private static ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

    // 3. Private constructor to prevent direct instantiation [5]
    private WebDriverManager() {}

    // 4. Public getInstance method with Double-Checked Locking [6, 7]
    public static WebDriverManager getInstance(String browser) {
        if (instance == null) {
            synchronized (WebDriverManager.class) { // Synchronized block for safety [7]
                if (instance == null) {
                    instance = new WebDriverManager();
                }
            }
        }

        // Initialize driver if the current thread's copy is null [8]
        if (threadLocalDriver.get() == null) {
            instance.initializeDriver(browser);
        }
        return instance;
    }

    // 5. Logic to set up individual browser drivers [9, 10]
    private void initializeDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                threadLocalDriver.set(new ChromeDriver());
                break;
            case "firefox":
                threadLocalDriver.set(new FirefoxDriver());
                break;
            case "edge":
                threadLocalDriver.set(new EdgeDriver());
                break;
            default:
                throw new IllegalStateException("Unsupported browser: " + browser);
        }
    }

    // 6. Return the local copy of the driver for the specific thread [11]
    public WebDriver getDriver() {
        return threadLocalDriver.get();
    }

    // 7. Cleanup to close and remove the driver from memory [12, 13]
    public static void quitBrowser() {
        if (threadLocalDriver.get() != null) {
            threadLocalDriver.get().quit();
            threadLocalDriver.remove();
        }
    }
}