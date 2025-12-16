package com.framework.utils;

import java.security.PublicKey;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	 public static ExtentReports extent;
	 public static synchronized ExtentReports getExtentReports() {
		if (extent == null) {
			String reportpath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportpath);
			spark.config().setReportName("Automation Test Report");
			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Enviroment", "QA");
			extent.setSystemInfo("Author", "Raj");
		}
		return extent;
	 }
}
