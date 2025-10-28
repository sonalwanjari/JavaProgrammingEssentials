package TestCodes;

public class exception {

   // static void getTotal(int num) throws Exception {}

    public static void main(String[] args) {
        double x = 10, y = 0;
        try{
            double getTotal = 10 % 0;
        } catch (Exception e) {
            System.out.println("Cannot "+e.getMessage());
        }
    }





















}