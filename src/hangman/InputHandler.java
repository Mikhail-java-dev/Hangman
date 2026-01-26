package hangman;

import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner;
    private final Renderer renderer;

    public InputHandler(Renderer renderer) {
        this.scanner = new Scanner(System.in);
        this.renderer = renderer;
    }

    public char enterTheLetter() {
        while (true) {
            renderer.printRequestForLetter();
            String input = scanner.nextLine().toUpperCase();
            if (input.length() == 1) {
                char letter = input.charAt(0);
                boolean isValid = isEnteredLetterValid(letter);
                if (isValid) {
                    return letter;
                } else {
                    renderer.printNotRussianLetterMessage();
                }
            } else if (input.isEmpty()) {
                renderer.printBlankInputMessage();
            } else {
                renderer.printNotOneLetterMessage();
            }
        }
    }

    private boolean isEnteredLetterValid(char letter) {
        if (letter == '¨' || (letter >= 'À' && letter <= 'ß')) {
            return true;
        } else {
            return false;
        }
    }

    public boolean enterYesOrNo(String message) {
        System.out.print(message + " ");
        renderer.printEnterYesOrNoMessage();
        while (true) {
            String input = scanner.nextLine().toUpperCase();
            if (input.length() == 1) {
                char letter = input.charAt(0);
                if (!isEnteredLetterValid(letter)) {
                    renderer.printNotRussianLetterMessage();
                    renderer.printRequestForLetter();
                } else if (letter != 'Í' && letter != 'Ä') {
                    renderer.printEnterYesOrNoMessage();
                } else if (letter == 'Í') {
                    return false;
                } else {
                    return true;
                }
            } else if (input.isEmpty()) {
                renderer.printBlankInputMessage();
                renderer.printEnterYesOrNoMessage();
            } else {
                renderer.printOnlyYesOrNoMessage();
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
