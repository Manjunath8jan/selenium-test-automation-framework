package com.example.pages;

import com.example.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Objects;

/**
 * HomePage class represents the home page of the application after successful login.
 * This class follows Page Object Model (POM) pattern by encapsulating web element locators
 * and methods that interact with those elements within the page class.
 * All WebDriver interactions are abstracted through ElementUtils for better maintainability.
 */
public final class HomePage {
    private final WebDriver driver;
    private final ElementUtils elementUtils;

    // Page element locators
    private static final By USER_PROFILE_DROPDOWN = By.id("user-profile");
    private static final By LOGOUT_OPTION = By.linkText("Logout");
    private static final By DASHBOARD_TITLE = By.className("dashboard-title");
    private static final By NAVIGATION_MENU = By.className("nav-menu");
    private static final By SEARCH_BOX = By.id("search-box");
    private static final By SEARCH_BUTTON = By.id("search-btn");
    private static final By NOTIFICATIONS_ICON = By.id("notifications");
    private static final By SETTINGS_LINK = By.linkText("Settings");
    private static final By HELP_LINK = By.linkText("Help");
    private static final By MAIN_CONTENT_AREA = By.id("main-content");
    private static final By SIDEBAR_MENU = By.className("sidebar");
    private static final By BREADCRUMB_NAV = By.className("breadcrumb");
    private static final By FOOTER = By.tagName("footer");

    /**
     * Constructor initializes HomePage with WebDriver instance.
     *
     * @param driver WebDriver instance
     * @throws IllegalArgumentException if driver is null
     */
    public HomePage(final WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "WebDriver instance cannot be null");
        this.elementUtils = new ElementUtils(driver);
    }

    /**
     * Gets the dashboard title text.
     *
     * @return dashboard title text
     */
    public String getDashboardTitle() {
        return elementUtils.getText(DASHBOARD_TITLE);
    }

    /**
     * Checks if dashboard title is displayed.
     *
     * @return true if dashboard title is displayed, false otherwise
     */
    public boolean isDashboardTitleDisplayed() {
        return elementUtils.isElementDisplayed(DASHBOARD_TITLE);
    }

    /**
     * Clicks on user profile dropdown.
     */
    public void clickUserProfileDropdown() {
        elementUtils.clickWhenReady(USER_PROFILE_DROPDOWN);
    }

    /**
     * Performs logout by clicking user profile dropdown and selecting logout option.
     */
    public void logout() {
        clickUserProfileDropdown();
        elementUtils.clickWhenReady(LOGOUT_OPTION);
    }

    /**
     * Performs search operation.
     *
     * @param searchTerm term to search for
     * @throws IllegalArgumentException if searchTerm is null
     */
    public void performSearch(final String searchTerm) {
        Objects.requireNonNull(searchTerm, "Search term cannot be null");
        
        elementUtils.enterText(SEARCH_BOX, searchTerm);
        elementUtils.clickWhenReady(SEARCH_BUTTON);
    }

    /**
     * Clicks on notifications icon.
     */
    public void clickNotificationsIcon() {
        elementUtils.clickWhenReady(NOTIFICATIONS_ICON);
    }

    /**
     * Navigates to settings page.
     */
    public void navigateToSettings() {
        elementUtils.clickWhenReady(SETTINGS_LINK);
    }

    /**
     * Navigates to help page.
     */
    public void navigateToHelp() {
        elementUtils.clickWhenReady(HELP_LINK);
    }

    /**
     * Checks if navigation menu is displayed.
     *
     * @return true if navigation menu is displayed, false otherwise
     */
    public boolean isNavigationMenuDisplayed() {
        return elementUtils.isElementDisplayed(NAVIGATION_MENU);
    }

    /**
     * Checks if sidebar menu is displayed.
     *
     * @return true if sidebar menu is displayed, false otherwise
     */
    public boolean isSidebarMenuDisplayed() {
        return elementUtils.isElementDisplayed(SIDEBAR_MENU);
    }

    /**
     * Checks if search box is displayed.
     *
     * @return true if search box is displayed, false otherwise
     */
    public boolean isSearchBoxDisplayed() {
        return elementUtils.isElementDisplayed(SEARCH_BOX);
    }

    /**
     * Checks if notifications icon is displayed.
     *
     * @return true if notifications icon is displayed, false otherwise
     */
    public boolean isNotificationsIconDisplayed() {
        return elementUtils.isElementDisplayed(NOTIFICATIONS_ICON);
    }

    /**
     * Gets the current page title.
     *
     * @return page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Gets the current page URL.
     *
     * @return current page URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Waits for the home page to load completely.
     */
    public void waitForPageToLoad() {
        elementUtils.waitForElementVisible(DASHBOARD_TITLE);
        elementUtils.waitForElementVisible(USER_PROFILE_DROPDOWN);
        elementUtils.waitForElementVisible(NAVIGATION_MENU);
    }

    /**
     * Gets all navigation menu items.
     *
     * @return list of navigation menu item texts
     */
    public List<String> getNavigationMenuItems() {
        final List<WebElement> menuItems = elementUtils.waitForElementsVisible(
            By.cssSelector(".nav-menu li a")
        );
        return menuItems.stream()
                .map(WebElement::getText)
                .toList();
    }

    /**
     * Clicks on a specific navigation menu item.
     *
     * @param menuItemText text of the menu item to click
     * @throws IllegalArgumentException if menuItemText is null
     */
    public void clickNavigationMenuItem(final String menuItemText) {
        Objects.requireNonNull(menuItemText, "Menu item text cannot be null");
        
        final By menuItemLocator = By.xpath("//nav[@class='nav-menu']//a[text()='" + menuItemText + "']");
        elementUtils.clickWhenReady(menuItemLocator);
    }

    /**
     * Gets the breadcrumb navigation text.
     *
     * @return breadcrumb navigation text
     */
    public String getBreadcrumbText() {
        return elementUtils.getText(BREADCRUMB_NAV);
    }

    /**
     * Checks if breadcrumb navigation is displayed.
     *
     * @return true if breadcrumb is displayed, false otherwise
     */
    public boolean isBreadcrumbDisplayed() {
        return elementUtils.isElementDisplayed(BREADCRUMB_NAV);
    }

    /**
     * Gets the main content area text.
     *
     * @return main content area text
     */
    public String getMainContentText() {
        return elementUtils.getText(MAIN_CONTENT_AREA);
    }

    /**
     * Checks if main content area is displayed.
     *
     * @return true if main content area is displayed, false otherwise
     */
    public boolean isMainContentDisplayed() {
        return elementUtils.isElementDisplayed(MAIN_CONTENT_AREA);
    }

    /**
     * Gets the footer text.
     *
     * @return footer text
     */
    public String getFooterText() {
        return elementUtils.getText(FOOTER);
    }

    /**
     * Checks if footer is displayed.
     *
     * @return true if footer is displayed, false otherwise
     */
    public boolean isFooterDisplayed() {
        return elementUtils.isElementDisplayed(FOOTER);
    }

    /**
     * Scrolls to the footer of the page.
     */
    public void scrollToFooter() {
        elementUtils.scrollToElement(FOOTER);
    }

    /**
     * Hovers over the user profile dropdown.
     */
    public void hoverOverUserProfile() {
        elementUtils.hoverOverElement(USER_PROFILE_DROPDOWN);
    }
}