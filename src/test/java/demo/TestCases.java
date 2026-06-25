package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;

import java.time.Duration;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;
        WebDriverWait wait;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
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
                wait = new WebDriverWait(driver, Duration.ofSeconds(20));

                driver.manage().window().maximize();
        }

        @Test
        public void testCase01() throws InterruptedException {

                System.out.println("Start testCase01");

                driver.get("https://www.youtube.com/");

                wait.until(ExpectedConditions.urlContains("youtube.com/"));

                String currentUrl = driver.getCurrentUrl();
                System.out.println(currentUrl);

                Assert.assertTrue(currentUrl.contains("youtube.com/"), "Failed to navigate to youtube");
                Wrappers.clickOnBurgerButton(driver);
                Wrappers.guideLinks(driver, "About");

                Thread.sleep(1000);

                String aboutPageText = driver.findElement(By.xpath("//div[contains(@class,'glue-content')]")).getText();
                System.out.println(aboutPageText);

                System.out.println("End testCase01");

        }

        @Test
        public void testCase02() throws InterruptedException {

                System.out.println("Start testCase02");

                String lastMovieLocatorXpath = "//span[text()='Top selling']/ancestor::div[@id='dismissible']//ytd-grid-movie-renderer[last()]";
                String genreXpathSuffix = "//span[@class=\"grid-movie-renderer-metadata style-scope ytd-grid-movie-renderer\"]";
                String badgeRatingSuffix = "//badge-shape[contains(@class,\"ytBadgeShapeDefault\")]//div[@class=\"ytBadgeShapeText\"]";

                By lastMovieLocator = By.xpath(lastMovieLocatorXpath);
                By lastMovieGenreLocator = By.xpath(lastMovieLocatorXpath + genreXpathSuffix);
                By lastMovieBadgeLocator = By.xpath(lastMovieLocatorXpath + badgeRatingSuffix);

                // driver.navigate().back(); // navigate to the previous page
                // Thread.sleep(1000);

                driver.get("https://www.youtube.com/");

                Wrappers.clickOnBurgerButton(driver);

                Wrappers.exploreSectionNavigation(driver, "Movies");
                Wrappers.rightArrowClickUntilDisappears(driver);
                String retrievedGenre = Wrappers.getMovieGenre(driver, lastMovieGenreLocator);
                String retrievedBadgeRating = Wrappers.getMovieBadgeRating(driver, lastMovieBadgeLocator);

                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(retrievedGenre.equals("Comedy") || retrievedGenre.equals("Drama")
                                || retrievedGenre.equals("Animation"));
                softAssert.assertTrue(retrievedBadgeRating.equals("A") || retrievedBadgeRating.equals("U/A")
                                || retrievedBadgeRating.equals("U"));
                softAssert.assertAll();

                System.out.println(retrievedGenre);
                System.out.println(retrievedBadgeRating);

                System.out.println("End testCase02");
        }

        @Test
        public void testCase03() throws InterruptedException {

                System.out.println("Start testCase03");

                String lastMusicPlayList = "(//ytd-two-column-browse-results-renderer[@page-subtype='music']//div[@id='content'])[1]//ytd-rich-item-renderer[last()]";
                String lastMusicTitleSuffix = "//a[@class='ytLockupMetadataViewModelTitle']//span";

                By lastMusicPlayListLocator = By.xpath(lastMusicPlayList);
                By lastMusicTitleLocator = By.xpath(lastMusicPlayList + lastMusicTitleSuffix);

                driver.get("https://www.youtube.com/");

                Wrappers.clickOnBurgerButton(driver);
                Wrappers.exploreSectionNavigation(driver, "Music");

                String retrieveLastMusicTitle = Wrappers.getlastMusicPlayListTitle(driver, lastMusicTitleLocator);
                System.out.println(retrieveLastMusicTitle);

                int songCount = Wrappers.getMusicPlaylistCount(driver);
                SoftAssert sa = new SoftAssert();
                sa.assertTrue(songCount <= 50, "Song Count is greater than 50 ");

                System.out.println("End testCase03");

        }

        @Test
        public void testCase04() throws InterruptedException {

                System.out.println("Start testCase04");

                driver.get("https://www.youtube.com/");

                Wrappers.clickOnBurgerButton(driver);
                Wrappers.showMoreButton(driver);
                Wrappers.exploreSectionNavigation(driver, "News");

                String newsBaseXpath = "//span[text()='Latest news posts']/ancestor::div[@id='dismissible']//ytd-rich-item-renderer";
                String titleSuffix = "//div[@id='header']";
                String bodySuffix = "//div[@id='body']";
                String likesSuffix = "//span[@id='vote-count-middle']";

                By newsItemLocator = By.xpath(newsBaseXpath);
                By newsTitleLocator = By.xpath(newsBaseXpath + titleSuffix);
                By newsBodyLocator = By.xpath(newsBaseXpath + bodySuffix);
                By newsLikesLocator = By.xpath(newsBaseXpath + likesSuffix);

                long totalLikes = 0;

                for (int i = 0; i < 3; i++) {

                        String title = Wrappers.findElementandPrint(driver, newsTitleLocator, i);
                        System.out.println("Post " + (i + 1) + " Title : " + title);

                        String body = Wrappers.findElementandPrint(driver, newsBodyLocator, i);
                        System.out.println("Post " + (i + 1) + " Body  : " + body);

                        try {
                                String rawLikes = Wrappers.findElementandPrint(driver, newsLikesLocator, i);

                                totalLikes = totalLikes + Wrappers.convertToNumericValue(rawLikes);
                        } catch (Exception e) {
                                System.out.println("Likes not present" + e.getMessage());
                        }

                }

                System.out.println("Total likes count is :" +totalLikes);
                System.out.println("End testCase04");

        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}