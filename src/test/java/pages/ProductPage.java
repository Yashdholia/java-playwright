package pages;

import com.microsoft.playwright.Page;

public class ProductPage {

    private Page page;

    public ProductPage(Page page) {
        this.page = page;
    }

    public void addToCart() {
        page.onceDialog(dialog -> dialog.accept());
        page.click("text=Add to cart");
    }
}