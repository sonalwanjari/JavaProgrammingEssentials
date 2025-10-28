package July24;
class CombinedStringTask {
    public static void main(String[] args) {
        String input = "Sonali loves JAVA Automation";

        input = input.trim();

        if (input.contains("Automation")) {
            input = input.replace("JAVA", "Selenium");
        }

        input = input.toUpperCase();
        System.out.println("Final: " + input);

        int count = 0;
        for (char c : input.toCharArray()) {
            if (c == 'A') count++;
        }
        System.out.println("Total 'A': " + count);

        char[] chars = input.toCharArray();
        // Bubble sort
        for (int i = 0; i < chars.length - 1; i++) {
            for (int j = 0; j < chars.length - 1 - i; j++) {
                if (chars[j] > chars[j + 1]) {
                    char temp = chars[j];
                    chars[j] = chars[j + 1];
                    chars[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted characters: " + new String(chars));
    }
}
