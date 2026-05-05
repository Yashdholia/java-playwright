package pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate("https://www.demoblaze.com/");
    }

    public void selectProduct(String product) {
        page.click("text=" + product);
    }
}