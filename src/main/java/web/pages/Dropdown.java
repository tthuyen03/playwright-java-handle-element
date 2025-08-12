package web.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.SelectOption;

public class Dropdown {
    private Page page;

    public Dropdown(Page page) {
        this.page = page;
    }

    private final Locator dropdown = page.locator("#dropdown");

    //Select by value
    public void selectOptionByValue(String option) {
        dropdown.selectOption(option);
    }

    //Select by index
    public void selectOptionByIndex(int index) {
        dropdown.selectOption(new SelectOption().setIndex(index));
    }

    //Select by label
    public void selectOptionByVisibleText(String text) {
        dropdown.selectOption(new SelectOption().setLabel(text));
    }
}
