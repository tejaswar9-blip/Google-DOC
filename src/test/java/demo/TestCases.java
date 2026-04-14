package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
import org.openqa.selenium.WebElement;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

 
public class TestCases {
    ChromeDriver driver; 
    
    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Start Test Case: testCase01");
        
        // 1. Navigate to the form
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        Wrappers.waitForElement(driver, By.xpath("//span[text()='Name']"));

        // 2. Fill in "Crio Learner" in the 1st text box (Name)
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='Name']]//input[@type='text']"), "Crio Learner");

        // 3. Write "I want to be the best QA Engineer! [epoch time]"
        long epoch = System.currentTimeMillis() / 1000;
        String message = "I want to be the best QA Engineer! " + epoch;
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='Why are you practicing Automation?']]//textarea"), message);

        // 4. Enter Automation Experience (Radio button)
        Wrappers.clickElement(driver, By.xpath("//span[text()='0 - 2']"));

        // 5. Select Java, Selenium, and TestNG (Checkboxes)
        Wrappers.clickElement(driver, By.xpath("//span[text()='Java']"));
        Wrappers.clickElement(driver, By.xpath("//span[text()='Selenium']"));
        Wrappers.clickElement(driver, By.xpath("//span[text()='TestNG']"));

        // 6. Address Dropdown (Selecting "Mr")
        Wrappers.clickElement(driver, By.xpath("//div[@role='listitem' and .//span[text()='How should you be addressed?']]//div[@role='listbox']"));
        Wrappers.clickElement(driver, By.xpath("//div[@role='option']//span[text()='Mr']"));

        // 7. Date 7 days ago
        LocalDate date7DaysAgo = LocalDate.now().minusDays(7);
        Wrappers.clickElement(driver, By.xpath("//div[@role='listitem' and .//span[text()='What was the date 7 days ago?']]//input[@aria-label='Day of the month']/ancestor::div[contains(@class,'rFrNMe')]"));
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='What was the date 7 days ago?']]//input[@aria-label='Day of the month']"), String.format("%02d", date7DaysAgo.getDayOfMonth()));
        Wrappers.clickElement(driver, By.xpath("//div[@role='listitem' and .//span[text()='What was the date 7 days ago?']]//input[@aria-label='Month']/ancestor::div[contains(@class,'rFrNMe')]"));
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='What was the date 7 days ago?']]//input[@aria-label='Month']"), String.format("%02d", date7DaysAgo.getMonthValue()));
        Wrappers.clickElement(driver, By.xpath("//div[@role='listitem' and .//span[text()='What was the date 7 days ago?']]//input[@aria-label='Year']/ancestor::div[contains(@class,'rFrNMe')]"));
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='What was the date 7 days ago?']]//input[@aria-label='Year']"), String.valueOf(date7DaysAgo.getYear()));

        // 8. Provide the time (07:30)
        Wrappers.clickElement(driver, By.xpath("//div[@role='listitem' and .//span[text()='What is the time right now?']]//input[@aria-label='Hour']/ancestor::div[contains(@class,'rFrNMe')]"));
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='What is the time right now?']]//input[@aria-label='Hour']"), "07");
        Wrappers.clickElement(driver, By.xpath("//div[@role='listitem' and .//span[text()='What is the time right now?']]//input[@aria-label='Minute']/ancestor::div[contains(@class,'rFrNMe')]"));
        Wrappers.enterText(driver, By.xpath("//div[@role='listitem' and .//span[text()='What is the time right now?']]//input[@aria-label='Minute']"), "30");

        // 9. Submit the form
        driver.findElement(By.xpath("//span[text()='Submit']")).click();

        // 10. Read the final confirmation message after submission
        By confirmationMessageLocator = By.xpath("//div[contains(@class,'freebirdFormviewerViewResponseConfirmationMessage')]");
        WebElement confirmationMessageElement = Wrappers.waitForElement(driver, confirmationMessageLocator);
        String confirmationText = confirmationMessageElement.getText();
        System.out.println("Confirmation message: " + confirmationText);
    }

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}