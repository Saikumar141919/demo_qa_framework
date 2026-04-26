package com.demoqa.framework.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriver driver;

	// ======= Elements ========

	/* Header Element section */
	private WebElement elementsHeader(String headers) {
		return driver.findElement(By.xpath("//div[@class='card-body']/h5[text()='" + headers + "']"));
	}

	private WebElement getSectionCollapse(String section) {
		return driver.findElement(By
				.xpath("//div[text()='" + section + "']/ancestor::span[@class='group-header']/following-sibling::div"));
	}

	private WebElement menuList(String name) {
		return driver.findElement(By.xpath("//div[text()='" + name + "']"));
	}

	// ========== Methods ============

	public BasePage(WebDriver driver) {
		this.driver = driver;
	}

	protected void scrollToElement(WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
	}

	// Wait for elements to be visible
	protected WebElement waitUntilElementVisible(WebElement element, int seconds) {
		WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		return customWait.until(ExpectedConditions.visibilityOf(element));
	}

	// Wait for element to be clickable
	protected WebElement waitUntilElementClickable(WebElement element, int seconds) {
		WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		return customWait.until(ExpectedConditions.elementToBeClickable(element));
	}

	// To click on the header sections in the homepage
	public void clickHeaderSection(String headers) {
		waitUntilElementVisible(elementsHeader(headers), 20);
		scrollToElement(elementsHeader(headers));
		waitUntilElementClickable(elementsHeader(headers), 20).click();
	}

	// To click the menu list item if it not expanded
	public void clickNonExpandedMenuList(String section, String name) {
		String classvalue = getSectionCollapse(section).getAttribute("class");
		if (classvalue.contains("collapse") && !classvalue.contains("show")) {
			waitUntilElementVisible(menuList(name), 20);
			waitUntilElementClickable(menuList(name), 20).click();
		}

	}

}
