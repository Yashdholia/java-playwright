package utils;

import com.microsoft.playwright.*;

public class DeviceFactory {

    public static BrowserContext getDevice(Browser browser, String device) {

        switch (device.toLowerCase()) {

            case "mobile":
                return browser.newContext(new Browser.NewContextOptions()
                        .setViewportSize(375, 812));

            case "tablet":
                return browser.newContext(new Browser.NewContextOptions()
                        .setViewportSize(768, 1024));

            default:
                return browser.newContext(); 
        }
    }
}
