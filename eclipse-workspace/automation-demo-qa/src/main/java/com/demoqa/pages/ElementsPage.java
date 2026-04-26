package com.demoqa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.demoqa.framework.base.BasePage;

public class ElementsPage extends BasePage {

	// ====== Elements ==============

	@FindBy(xpath = "//span[text()='Text Box']")
	private WebElement textBox;

	@FindBy(id = "userName")
	private WebElement fullName;

	@FindBy(id = "userEmail")
	private WebElement email;

	@FindBy(id = "currentAddress")
	private WebElement currentAddress;

	@FindBy(id = "permanentAddress")
	private WebElement permanentAddress;

	@FindBy(id = "submit")
	private WebElement submitbtn;

	@FindBy(id = "output")
	private WebElement output;

	// ====== Methods ===============

	public ElementsPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// To click text box
	public void clickTextBox() {
		waitUntilElementVisible(textBox, 20);
		scrollToElement(textBox);
		textBox.click();
	}

	// To fill text box fields ---> fill in separate methods
	public void userNameFields(String userName) {
		waitUntilElementVisible(fullName, 20);
		scrollToElement(fullName);
		fullName.sendKeys(userName);
	}

	// To fill text box fields ---> fill in separate methods
	public void userEmail(String useremail) {
		waitUntilElementVisible(email, 20);
		scrollToElement(email);
		email.sendKeys(useremail);
	}

	// To fill text box fields ---> fill in separate methods
	public void currentAddressfiled(String currAddress) {
		waitUntilElementVisible(currentAddress, 20);
		scrollToElement(currentAddress);
		currentAddress.sendKeys(currAddress);
	}

	// To fill text box fields ---> fill in separate methods
	public void permanentAddressfiled(String pAddress) {
		waitUntilElementVisible(permanentAddress, 20);
		scrollToElement(permanentAddress);
		permanentAddress.sendKeys(pAddress);
	}

	public void submitbutton() {
		waitUntilElementVisible(submitbtn, 20);
		scrollToElement(submitbtn);
		submitbtn.click();
	}

	public String getOutputText() {
		return output.getText();
	}

}
