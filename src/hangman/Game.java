package hangman;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private static final int MAX_ERRORS_ALLOWED = 6;
    private final Dictionary dictionary;
    private final InputHandler inputHandler;
    private final Renderer renderer;

    public Game(Dictionary dictionary, Renderer renderer, InputHandler inputHandler) {
        this.dictionary = dictionary;
        this.renderer = renderer;
        this.inputHandler = inputHandler;
    }

    public void startGame() {
        renderer.printHeader();
        if (inputHandler.enterYesOrNo(Renderer.PLAY_OR_NOT)) {
            while (true) {
                playRound();
                if (!inputHandler.enterYesOrNo(Renderer.REQUEST_FOR_ANOTHER_ROUND)) {
                    break;
                }
            }
        }
        renderer.printGoodByeMessage();
    }

    public char getUniqueLetter(List<Character> usedLetters) {
        char letter;
        while (true) {
            letter = inputHandler.enterTheLetter();
            if (usedLetters.contains(letter)) {
                renderer.printAlreadyUsedLetterMessage();
            } else {
                break;
            }
        }
        return letter;
    }

    public void playRound() {
        int errorsCount = 0;
        List<Character> usedLetters = new ArrayList<>();
        String word = dictionary.selectSecretWord();
        SecretWord secretWord = new SecretWord(word);

        while (errorsCount < MAX_ERRORS_ALLOWED && !secretWord.isWordCompletelyGuessed()) {
            renderer.printGallows(errorsCount);
            renderer.printWordMask(secretWord.returnWordMaskToDisplay());
            if (!usedLetters.isEmpty()) {
                renderer.printUsedLetters(usedLetters);
            }
            char letter = getUniqueLetter(usedLetters);
            usedLetters.add(letter);
            if (secretWord.checkLetterInWord(letter)) {
                renderer.printCorrectLetterMessage();
            } else {
                renderer.printWrongLetterMessage();
                errorsCount++;
            }
        }
        if (secretWord.isWordCompletelyGuessed()) {
            renderer.printWinMessage(word);
        } else {
            renderer.printLostMessage(word);
        }
    }
}
