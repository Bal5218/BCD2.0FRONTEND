
package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyser implements IRetryAnalyzer {

    private int count = 0;

    private static final int MAX_RETRY = 1;

    @Override
    public boolean retry(ITestResult result) {

        if (count < MAX_RETRY) {

            count++;

            System.out.println(
                    "Retrying CAM Test Case: " + result.getName()
            );

            System.out.println(
                    "Retry Count: " + count
            );

            return true;
        }

        System.out.println(
                "Retry limit reached for: " + result.getName()
        );

        return false;
    }
}
