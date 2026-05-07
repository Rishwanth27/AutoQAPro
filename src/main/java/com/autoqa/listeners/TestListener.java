package com.autoqa.listeners;

import com.autoqa.base.BaseTest;
import com.autoqa.utils.ExtentManager;
import com.autoqa.utils.ScreenshotUtil;

import com.aventstack.extentreports.*;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    ExtentReports extent =
            ExtentManager.getReport();

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getName()
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String path =
                ScreenshotUtil.captureScreenshot(
                        BaseTest.driver,
                        result.getName()
                );

        test.fail(result.getThrowable());

        try {

            test.addScreenCaptureFromPath(path);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {

        extent.flush();
    }
}