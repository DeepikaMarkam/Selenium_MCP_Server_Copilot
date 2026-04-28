package org.testingcart;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Custom TestNG Listener for logging test execution
 */
public class TestListener implements ITestListener {

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void onStart(ITestContext context) {
        System.out.println("════════════════════════════════════════════════");
        System.out.println("🧪 Test Suite Started: " + context.getName());
        System.out.println("📅 Start Time: " + LocalDateTime.now().format(formatter));
        System.out.println("════════════════════════════════════════════════\n");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n════════════════════════════════════════════════");
        System.out.println("✅ Test Suite Finished: " + context.getName());
        System.out.println("📅 Finish Time: " + LocalDateTime.now().format(formatter));
        System.out.println("────────────────────────────────────────────────");
        System.out.println("✅ Passed Tests: " + context.getPassedTests().size());
        System.out.println("❌ Failed Tests: " + context.getFailedTests().size());
        System.out.println("⏭️  Skipped Tests: " + context.getSkippedTests().size());
        System.out.println("────────────────────────────────────────────────");
        System.out.println("Total Duration: " +
            (context.getEndDate().getTime() - context.getStartDate().getTime()) + " ms");
        System.out.println("════════════════════════════════════════════════\n");
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("▶️  Starting Test: " + result.getTestClass().getRealClass().getSimpleName() +
            "." + result.getMethod().getMethodName());
        System.out.println("   ⏰ Time: " + LocalDateTime.now().format(formatter));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("✅ PASSED: " + result.getMethod().getMethodName());
        System.out.println("   ⏱️  Duration: " + (result.getEndMillis() - result.getStartMillis()) + " ms\n");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("❌ FAILED: " + result.getMethod().getMethodName());
        System.out.println("   ⏱️  Duration: " + (result.getEndMillis() - result.getStartMillis()) + " ms");
        System.out.println("   📋 Error: " + result.getThrowable().getMessage() + "\n");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("⏭️  SKIPPED: " + result.getMethod().getMethodName());
        System.out.println("   Reason: " + result.getSkipCausesAsString() + "\n");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("⚠️  FAILED BUT WITHIN SUCCESS PERCENTAGE: " + result.getMethod().getMethodName() + "\n");
    }
}

