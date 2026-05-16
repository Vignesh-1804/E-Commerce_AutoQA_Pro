// ExtentManager.java

package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import constants.FrameworkConstants;

public class ExtentManager {

    static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if (extent == null) {

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            FrameworkConstants.REPORT_PATH);

            reporter.config()
                    .setReportName(
                            FrameworkConstants.REPORT_NAME);

            extent = new ExtentReports();

            extent.attachReporter(reporter);
        }

        return extent;
    }
}