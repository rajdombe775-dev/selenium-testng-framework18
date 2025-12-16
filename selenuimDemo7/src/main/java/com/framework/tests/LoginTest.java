package com.framework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.framework.base.BaseTest;
import com.framework.pages.HomePage;
import com.framework.pages.LoginPage;

public class LoginTest extends BaseTest {

  @Test
  public void vaildLoginTest() {
	  LoginPage login = new  LoginPage(driver);
	  login.enterUserName("standard_user");
	  login.enterUserPassword("secret_sauce");
	  login.clickLogin();

	  HomePage home = new  HomePage(driver);
	  String header = home.getHeaderText();
	  Assert.assertEquals(header, "Products", "Login Failed or wrong header");
  }
}
