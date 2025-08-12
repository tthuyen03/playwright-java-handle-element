package web.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class DragAndDrop {
    private Page page;
    public DragAndDrop(Page page) {
        this.page = page;
    }
    private final Locator source = page.locator("#column-a");
    private final Locator target = page.locator("#column-b"); // Locator

    public void dragAndDrop() {
        source.dragTo(target); // Locator
    }
}
