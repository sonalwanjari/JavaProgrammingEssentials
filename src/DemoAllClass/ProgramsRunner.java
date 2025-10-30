package DemoAllClass;

import July3.PrintSqaureWithFunction;

public class ProgramsRunner {

    public static void main(String[] args) {

        System.out.println("======= CALLING MAIN FUNCTIONS =======");

        System.out.println("\n-------[ Patterns & Series ]-------");
        PatternsUtilities.getFibonacci(8);
        System.out.println("Git test");

        System.out.println("Change from main branch");
//keeping only main branch

        System.out.println("\n\n2) Inverted Triangle: ");
        PatternsUtilities.getArea(2);

        System.out.println("\n3) Printing Square");
        PatternsUtilities sqrObj = new PatternsUtilities();
        sqrObj.getSQArea(4);

        System.out.println("\n4) Print Right Triangle");
        PatternsUtilities.getRTArea(2);

        System.out.println("\n5) Prime number checker");
        int inputValue = 7; // Now, store the input in a variable to use in the display statement
        System.out.print(PatternsUtilities.checkPrime(inputValue)? inputValue +" is a Prime Number." : inputValue + " is NOT a Prime Number.");

        System.out.println("\n\n-------[ Loops ]-------");
        System.out.println("\n1) Factorial of 9 is " +LoopsUtilities.getFacto(9,1));

        System.out.println("\n2) Palindrome");
        int value1 = 8998;
        int value2 = 86678;
        System.out.println(" (i) Check if the given number => " +value2+ " is Palindrome? \n Result - " +LoopsUtilities.checkPalindrome(value2));
        System.out.println(" (ii) Check if the given number => " +value1+ " is Palindrome? \n Result - " +LoopsUtilities.checkPalindrome(value1));

        System.out.println("\n3) Reverse of a Number");
        LoopsUtilities checkObj = new LoopsUtilities();
        int printNum = 89023 ;
        System.out.println("Number given " +printNum+ "\n It's reverse-->" +checkObj.getReverse(printNum));

        System.out.println("\n4) Printing table");
        LoopsUtilities tableObj = new LoopsUtilities();
        int tnum = 91;
        System.out.println("Table of "+tnum);
        tableObj.table(tnum);

        System.out.println("\n-------[ Arrays ]-------");
        System.out.println("\n1) 1 D - Anonymous Array");
        ArrayUtilities array1DObj = new ArrayUtilities();
        array1DObj.print1DArrayAnonFunction(new int[]{12,34,67});

        System.out.println("\n2) 2 D - Anonymous Array");
        ArrayUtilities array2DObj = new ArrayUtilities();
        array2DObj.print2DArrayAnonFunction(new int[][]{{86, 10, 77},{78, 90}});

        System.out.println("\n3) Finding second Min & Max ");
        ArrayUtilities minmax2Obj = new ArrayUtilities();
        minmax2Obj.methodCreation( new double[] {5.11, 5.10, -6.1, -12.9,0.3, 0.20, 9.15});

        System.out.println("\n4) Finding Min Max");
        ArrayUtilities minmaxObj = new ArrayUtilities();
        System.out.println("Given array : [Q,W,E,R,T,Y]");
        minmaxObj.methodMinMax(new char[] {'Q','W','E','R','T','Y'});

        System.out.println("\n5) Find Duplicates");
        ArrayUtilities findDupesObj = new ArrayUtilities();
        findDupesObj.findAndPrintDuplicates(new char[] {'A', 'C', 'P', 'K', 'A', 'C'});

        System.out.println("\n-------[ Types of Sorting ]-------");

        System.out.println("\n1) Bubble Sort");
        SortingUtilities.methodCharSort(new char[] {'B', 'A', 'D', 'C'});

        System.out.println("\n\n2) Bubble String Sort");
        SortingUtilities.methodBubbleString(new String[] {"Bat", "Ant", "Dog", "Cat"});

        System.out.println("\n\n3) Insertion Sort");
        SortingUtilities insObj = new SortingUtilities();
        insObj.methodSort(new char[]{'V', 'T', 'C', 'R'});

        System.out.println("\n\n4) Linear Search");
        char[] alpha = {'A', 'B', 'C', 'D', 'E'};
        char search = 'C';
        int result = SortingUtilities.methodLinear(alpha, search);
        if (result != -1) {
            System.out.println("Character '" + search + "' found at index: " + result);
        } else {
            System.out.println("Character '" + search + "' not found in the array.");
        }

        System.out.println("\n\n\n======= END =======");

        }




    }





