package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import utils.DeviceFactory;

public class BaseTest {

    protected static Playwright playwright;
    protected static Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeAll
    static void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
    }

    @BeforeEach
    void createContext(TestInfo testInfo) {

    String device = System.getProperty("device", "laptop");

    context = DeviceFactory.getDevice(browser, device);
    page = context.newPage();
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @AfterAll
    static void close() {
        browser.close();
        playwright.close();
    }
}