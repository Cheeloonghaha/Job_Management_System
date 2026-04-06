
package utility_;

public class ErrorMessageUI {

    public static void displayInvalidChoiceMessage() {
        System.out.println("\nInvalid choice");
    }

    public static void displayExitMessage() {
        System.out.println("\nExiting system...");
    }
    
    public static boolean containsAlphabetic(String input) {
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                System.out.println("\nError: Input contains alphabetic characters. Please enter numbers only.");
                return true;
            }
        }
        return false;
    }
}
