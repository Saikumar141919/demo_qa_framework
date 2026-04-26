package com.demoqa.tests;

import com.demoqa.framework.base.BaseTest;
import com.demoqa.pages.ElementsPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.demoqa.framework.base.BasePage;

public class MenuListElementTest extends BaseTest {
	private ElementsPage elementsPage;
	private BasePage basePage;

	@Test
	public void verifyTextBoxFunctionality() { // ---> provide dataprovide for fields
		String elements = "Elements";
		String name = "Catherine";
		String emailId = "catherine@mail.com";
		String currAddress = "California";
		String pAddress = "New Jersey";
		// initialize page objects after WebDriver is created in BaseTest.setup()
		basePage = new BasePage(driver);
		elementsPage = new ElementsPage(driver);

		basePage.clickHeaderSection(elements);
		basePage.clickNonExpandedMenuList(elements, elements);
		elementsPage.clickTextBox();
		elementsPage.userNameFields(name);
		elementsPage.userEmail(emailId);
		elementsPage.currentAddressfiled(currAddress);
		elementsPage.permanentAddressfiled(pAddress);
		elementsPage.submitbutton();
		String actualText = elementsPage.getOutputText().trim();
		String[] lines = actualText.split("\n");
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(lines[0], "Name:" + name, "Name mismatch");
		softAssert.assertEquals(lines[1], "Email:" + emailId, "Email mismatch");
		softAssert.assertTrue(lines[2].contains(currAddress), "Current Address mismatch");
		softAssert.assertTrue(lines[3].contains(pAddress), "Permanent Address mismatch");
		softAssert.assertAll();
//		Alternate way to assert
//		String expectedText = String.format("Name:%s\nEmail:%s\nCurrent Address :%s\nPermananet Address :%s",name,emailId,currAddress,pAddress);
//		String actualText=elementsPage.getOutputText().trim();
//		Assert.assertEquals(actualText, expectedText, "output box values doesn't match");

	}

}
