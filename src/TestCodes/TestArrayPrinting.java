package TestCodes;

public class TestArrayPrinting {
    public static void main(String[] args) {

        String[] userNames = {"John", "Prince", "Patty", "Matthew"};

        for (int i = 2; i < userNames.length - 1; i++) {
            userNames[i] = userNames[i + 1];
        }
        int newLength = userNames.length;
        newLength--;

        for (int i = 0; i < newLength; i++){
            System.out.println(userNames[i]);
        }


    }
}