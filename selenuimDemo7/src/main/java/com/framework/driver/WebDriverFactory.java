package com.framework.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory {

	public static final ThreadLocal<WebDriver> tLDriver = new ThreadLocal<WebDriver>();

	public static WebDriver createDriver(String browser) {

	if (tLDriver.get() == null) {
	if ("chrome".equalsIgnoreCase(browser)) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--start-maximized");
	tLDriver.set(new ChromeDriver(options));
	}else {
	}
 }

	WebDriverManager.chromedriver().setup();
	tLDriver.set(new ChromeDriver());

	return tLDriver.get();
	}
	public static WebDriver getDriver(){
		return tLDriver.get();
	}
	public static void quiteDriver() {
		if(tLDriver.get()!=null) {
			tLDriver.get().quit();
			tLDriver.remove();
		}
	}
}
