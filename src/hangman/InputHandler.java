package hangman;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner;
    private final Renderer renderer;

    public InputHandler(Renderer renderer) {
        this.scanner = new Scanner(System.in, StandardCharsets.UTF_8);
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
        return letter == 'Ё' || (letter >= 'А' && letter <= 'Я');
    }

    public boolean enterYesOrNo(String message) {
        System.out.print(message + " ");
        renderer.printEnterYesOrNoMessage();
        while (true) {
            String input = scanner.nextLine().toUpperCase();
            if (input.length() == 1) {
                char letter = input.charAt(0);
                if (letter == 'Н') return false;
                if (letter == 'Д') return true;
                if (!isEnteredLetterValid(letter)) {
                    renderer.printNotRussianLetterMessage();
                    renderer.printEnterYesOrNoMessage();
                } else {
                    renderer.printEnterYesOrNoMessage();
                }
            } else if (input.isEmpty()) {
                renderer.printBlankInputMessage();
                renderer.printEnterYesOrNoMessage();
            } else {
                renderer.printOnlyYesOrNoMessage();
            }
        }
    }
}
