package com.framework.utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestNGMethod;

public class ScreenShortUtil {

	 public static String takeScreenshot(WebDriver driver, ITestNGMethod iTestNGMethod) {
		 try {
			 File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			 String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyymmdd_HHmmss"));
			 String destpath = System.getProperty("user.dir")+"/test-output/screenshots" + iTestNGMethod + "_" + timestamp + ".png";
			 File dest = new  File (destpath);
			 FileUtils.forceMkdirParent(dest);
			 FileUtils.copyFile(src, dest);
			 return destpath;
		 }catch (Exception e) {
			// TODO: handle exception
			 e.printStackTrace();
			 return null;
		}
	 }
}
