package org.example;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ITestListenerClass extends BaseClass implements  ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // String testName = result.getName();
        CaptureScreenShot(result.getMethod().getMethodName()+".jpg");
        // System.out.println("Screenshot captured for failed test: " + testName);
    }



























}
