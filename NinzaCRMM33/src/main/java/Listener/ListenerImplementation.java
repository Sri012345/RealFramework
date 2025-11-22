package Listener;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Config.BaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener{
public ExtentReports report;
public ExtentTest test;


	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("Excecution Started", true);
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, result.getMethod().getMethodName()+ "Excecution Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Excecution Sucessfully done", true);
		test.log(Status.PASS, result.getMethod().getMethodName()+ "Excecution Passed");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcase = result.getMethod().getMethodName();
		Date d = new Date();
	String newdate = d.toString().replace(" ", "_").replace(":", "_");
				TakesScreenshot ts = (TakesScreenshot)BaseClass.sdriver;
				  String file = ts.getScreenshotAs(OutputType.BASE64);
				 test.addScreenCaptureFromBase64String(file,testcase+newdate);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("Excecution Skipped", true);
		test.log(Status.FAIL, result.getMethod().getMethodName()+ "Excecution Failed");

	}

	@Override
	public void onStart(ISuite suite) {
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_"+newdate+".html");
		spark.config().setDocumentTitle("CRM");
		spark.config().setReportName("NinzaCrmReport");
		spark.config().setTheme(Theme.DARK);
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "window 11");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

}
