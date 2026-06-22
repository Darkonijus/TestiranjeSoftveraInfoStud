package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ReportManager {

    public static final String REPORT_PATH = "target/extent-report/report.html";

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();

    private ReportManager() {
    }

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("Infostud - Izvestaj testiranja");
            spark.config().setReportName("Infostud automatski testovi");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Aplikacija", "Infostud Poslovi");
            extent.setSystemInfo("OS", System.getProperty("os.name"));

            // Izvestaj se snima na kraju izvrsavanja (kada se ugasi JVM).
            Runtime.getRuntime().addShutdownHook(new Thread(ReportManager::flush));
        }
        return extent;
    }

    public static ExtentTest createTest(String name) {
        ExtentTest test = getInstance().createTest(name);
        CURRENT_TEST.set(test);
        return test;
    }

    public static ExtentTest getCurrentTest() {
        return CURRENT_TEST.get();
    }

    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }

}
