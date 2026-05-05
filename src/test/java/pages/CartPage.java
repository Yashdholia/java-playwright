package pages;

import com.microsoft.playwright.Page;


public class CartPage {

    private Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public void openCart() {
        page.click("text=Cart");
    }

  

public boolean isProductVisible(String product) {
    return page.locator("text=" + product).count() > 0;
}

    public void deleteProduct() {
        page.click("text=Delete");
    }
}