package demo.wrappers;

//import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import java.util.List;

import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    // UI Map
    private static By burgerButtonLocator = By.xpath("//yt-icon-button[@id = 'guide-button']//button[@id='button']");

    // Action methods
    public static void clickOnBurgerButton(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement menubar = driver.findElement(burgerButtonLocator);
        wait.until(ExpectedConditions.elementToBeClickable(menubar));
        menubar.click();
    }

    public static void guideLinks(WebDriver driver, String text) {

        WebElement element = driver.findElement(By.xpath("//a[text()='" + text + "']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();

    }

    public static void exploreSectionNavigation(WebDriver driver, String text) {

        WebElement element = driver.findElement(By.xpath("//a[@title ='" + text + "']"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    public static void rightArrowClickUntilDisappears(WebDriver driver) {
        String buttonXpath = "//ytd-item-section-renderer[.//span[text()='Top selling']]//div[@id='right-arrow']//button";
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // By locator = By.xpath("//ytd-item-section-renderer[.//span[text()='Top
        // selling']]//div[@id='right-arrow']//div[@class='ytSpecTouchFeedbackShapeFill']");
        By locator = By.xpath(buttonXpath);

        wait.until(ExpectedConditions.elementToBeClickable(locator));
        WebElement rightArrow = driver.findElement(locator);
        try {
            while (rightArrow.isDisplayed()) {
                rightArrow.click();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getMovieGenre(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(locator)));
        String genre = driver.findElement(locator).getText().split(" ")[0];
        return genre;
    }

    public static String getMovieBadgeRating(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(locator)));
        String badgeRating = driver.findElement(locator).getText();
        return badgeRating;
    }

    public static String getlastMusicPlayListTitle(WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        String lastMusicPlaylistName = driver.findElement(locator).getText();
        return lastMusicPlaylistName;
    }

    public static int getMusicPlaylistCount(WebDriver driver) {

        By songPlayListCountLocator = By.xpath(
                "(//ytd-two-column-browse-results-renderer[@page-subtype='music']//div[@id='content'])[1]//ytd-rich-item-renderer[last()]//div[@class='ytBadgeShapeText']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        wait.until(ExpectedConditions.elementToBeClickable(songPlayListCountLocator));

        WebElement songPlayListCountElement = driver.findElement(songPlayListCountLocator);

        String songPlayListText = songPlayListCountElement.getText();

        int songPlayListCount = Integer.parseInt(songPlayListText.replaceAll("[^\\d]", ""));

        return songPlayListCount;
    }

    public static void showMoreButton(WebDriver driver) {

        By showMoreLocator = By.xpath("//a[@title='Show more']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        WebElement showMoreButton = driver.findElement(showMoreLocator);

        wait.until(ExpectedConditions.elementToBeClickable(showMoreButton));
        showMoreButton.click();

    }

    public static String findElementandPrint(WebDriver driver, By locator, int index) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, index));

        List<WebElement> elements = driver.findElements(locator);
        WebElement targetElement = elements.get(index);

        String text = targetElement.getText();
        return text;

    }

    public static long convertToNumericValue(String value) {

        // Return 0 if the input is null, empty, or contains only whitespace

        if (value == null || value.trim().isEmpty()) {
            return 0;
        }

        // Trim the string to remove any leading or trailing spaces

        value = value.trim().toUpperCase(); // 1.2K

        // check if the last character is non-numeric and determine the multiplier

        char lastChar = value.charAt(value.length() - 1); // K

        int multiplier = 1;

        switch (lastChar) {
            case 'K':
                multiplier = 1000;
                break;

            case 'M':
                multiplier = 1000000;
                break;

            case 'B':
                multiplier = 1000000000;
                break;

            default:
                // if the last character is numeric, parse the entire string
                if (Character.isDigit(lastChar)) {
                    return Long.parseLong(value);
                }

        }
        // Extract the numeric part before the last character

        String numericPart = value.substring(0, value.length() - 1); // 100K (0,3) -> 100(1,2)
        double number = Double.parseDouble(numericPart); // 1.2

        // Calculate the final value
        return (long) (number * multiplier); // 1.2 * 1000 = 1200

    }
}
