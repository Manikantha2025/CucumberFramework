package stepdefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetup;

public class Hooks {

	TestContextSetup testContextSetup;
	public Hooks(TestContextSetup testContextSetup) {
		this.testContextSetup=testContextSetup;
	}
	
	@After
	public void AfterScenario() throws IOException {
//		testContextSetup.driver.quit();
//		testContextSetup.testBase.driver.quit();
		testContextSetup.testBase.webDriverManager().quit();
	}
	
	@AfterStep
	public void ToCaptureScreenshot(Scenario scenario) throws IOException {
		if(scenario.isFailed()) {
			TakesScreenshot ts=(TakesScreenshot) testContextSetup.testBase.webDriverManager();
			File sorcePath=ts.getScreenshotAs(OutputType.FILE);
			byte[] fileContent=FileUtils.readFileToByteArray(sorcePath);
			scenario.attach(fileContent, "image/png", "image");
		}
	}
}
