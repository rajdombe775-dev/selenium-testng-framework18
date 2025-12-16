package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

	private WebDriver driver;
	private By productsHeader = By.className("title");
	
	public HomePage(WebDriver driver) {
		this.driver =driver;
	}
	public String getHeaderText() {
		return driver.findElement(productsHeader).getText();
	}
}
