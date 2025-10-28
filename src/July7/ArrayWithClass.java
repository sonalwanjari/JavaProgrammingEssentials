package July7;

public class ArrayWithClass {
    public static void main(String[] args) {

        SprintS[] testData = new SprintS[2];

        testData[0] = new SprintS(101, false, 'S', "High");
        testData[1] = new SprintS(102, false, 'S', "Low");

        for (int i = 0; i < testData.length; i++) {
            System.out.println("Test Case ID   : " + testData[i].id);
            System.out.println("Test Results   : " + (testData[i].results ? "PASS" : "FAIL"));
            System.out.println("From Sprint    : " + testData[i].sprint);
            System.out.println("With Priority  : " + testData[i].priority);
            System.out.println(); // blank line

        }
    }
}
class SprintS {
    int id;
    boolean results;
    char sprint;
    String priority;

    // Constructor
    SprintS(int id, boolean results, char sprint, String priority) {
        this.id = id;
        this.results = results;
        this.sprint = sprint;
        this.priority = priority;
    }
}