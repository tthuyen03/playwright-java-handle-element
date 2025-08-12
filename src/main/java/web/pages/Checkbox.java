package web.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;


public class Checkbox {
    private Page page;

    public Checkbox(Page page) {
        this.page = page;
    }

    private final Locator firstCheckbox = page.locator("//input[@type='checkbox']").first();
    private final Locator secondCheckbox = page.locator("//input[@type='checkbox']").nth(1);

    public void checkFirstCheckbox() {
        firstCheckbox.check();
    }

    public void unCheckFirstCheckbox() {
        firstCheckbox.uncheck();
    }

    public void verifySecondCheckboxIsChecked() {
        secondCheckbox.isChecked();
    }

}
