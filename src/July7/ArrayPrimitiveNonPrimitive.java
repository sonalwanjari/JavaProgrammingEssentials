package July7;
import java.util.Arrays;  // to use Arrays.toString()

public class ArrayPrimitiveNonPrimitive {

    public static void main(String[] args) {

        // Primitive data type arrays - store basic values
        int[] testCaseId = {101, 102, 103, 104};  // Test Case IDs
        boolean[] testResults = {false, true, true, false};  // Test results (PASS/FAIL)
        char[] testSprint = {'S', 'S', 'T', 'T'};  // Sprints
        float[] testExecuteTime = {1.2F, 2.5F, 1.8F, 3.0F};  // Execution time of tests

        // Non-primitive data type arrays - store objects
        String[] testPriority = {"High", "Low", "Medium", "High"};  // Priority of each test
        String[] testModule = {"Opportunity_Page", "Opportunity_Line_Item", "Products", "Quotes"};  // Module names

        // Printing all Test Case IDs in one line
        System.out.println("Test Results of Case Ids " + Arrays.toString(testCaseId));
        System.out.println();  // for spacing

        // Loop through each test and display
        for (int i = 0; i < testCaseId.length; i++) { // i < length because array length is 4, it will stop at i=4

            System.out.println("Test Case ID  : " + testCaseId[i]);
            System.out.println("Module        : " + testModule[i]);

            // Ternary operator used - (condition) ? trueResult : falseResult
            //If testResults[i] == true, it prints "PASS"
            //Else it prints "FAIL"
            System.out.println("Test Results   : " + (testResults[i] ? "PASS" : "FAIL"));

            System.out.println("From Sprint    : " + testSprint[i]);
            System.out.println("With Priority  : " + testPriority[i]);
            System.out.println("Execution Time : " + testExecuteTime[i] + " sec");
            System.out.println();  // empty line between test cases
        }
    }
}
