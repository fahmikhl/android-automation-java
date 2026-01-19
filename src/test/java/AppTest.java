import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class AppTest {

    public static AppiumDriver driver;

    public static void main(String[] args) throws MalformedURLException {
        System.out.println("Hello World");
        openMobileApp();
        System.out.println("App launched successfully!");
    }

    public static void openMobileApp() throws MalformedURLException {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("deviceName", "emulator-5554");
        caps.setCapability("platformVersion", "13");
        caps.setCapability("appPackage", "com.saucelabs.mydemoapp.android");
        caps.setCapability("appActivity",
                "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        URL url = new URL("http://127.0.0.1:4723/");

        driver = new AppiumDriver(url, caps);
    }
}
