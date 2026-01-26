package hangman;

import java.util.List;

public class Renderer {

    private static final String USED_LETTERS_LIST = "Вы использовали следующие буквы:";
    private static final String WELCOME = "Привет!";
    private static final String USER_WINS = "Вы победили. Поздравляем!";
    private static final String SECRET_WORD_USED = "Загаданное слово:";
    private static final String USER_LOST = "Вы сделали максимальное количество ошибок и проиграли :(";
    private static final String ERRORS_COUNT = "Количество ошибок:";
    private static final String ALREADY_USED_LETTER = "Вы уже вводили эту букву. Пожалуйста, предложите другой вариант";
    private static final String LETTER_GUESSED = "Такая буква есть!";
    private static final String WRONG_LETTER = "Увы, такой буквы нет...";
    private static final String GOOD_BYE = "Принято. Хорошего дня!";
    private static final String REQUEST_FOR_LETTER = "Введите букву:";
    private static final String ONLY_ONE_LETTER_ALLOWED = "Нужна только одна буква. Пожалуйста, предложите другой вариант:";
    private static final String BLANK_INPUT = "Вы не ввели ничего, а мне нужна буква";
    private static final String ONLY_RUSSIAN_LETTER_ALLOWED = "Необходимо ввести букву алфавита русского языка";
    private static final String TRY_AGAIN = "Попробуйте еще раз";
    private static final String ENTER_YES_OR_NO = "Введите [Д]а или [Н]ет:";
    private static final String ENTER_Y_OR_N_ONLY = "Введите только одну букву - [Д] или [Н]:";
    public static final String PLAY_OR_NOT = "Сыграем в \"Виселицу\"?";
    public static final String REQUEST_FOR_ANOTHER_ROUND = "Сыграть еще один раунд?";

    private static final String HANGMAN_HEADER = "                                               \n"
            + "  /\\  /\\__ _ _ __   __ _ _ __ ___   __ _ _ __  \n"
            + " / /_/ / _` | '_ \\ / _` | '_ ` _ \\ / _` | '_ \\ \n"
            + "/ __  / (_| | | | | (_| | | | | | | (_| | | | |\n"
            + "\\/ /_/ \\__,_|_| |_|\\__, |_| |_| |_|\\__,_|_| |_|\n"
            + "                   |___/                       ";

    private static final String VICTORY = " +-+-+-+-+-+-+-+\n"
            + " |П|О|Б|Е|Д|А|!|\n"
            + " +-+-+-+-+-+-+-+";

    private static final String[] GALLOWS_STAGES_ARRAY = {
        "  +---+\n"
        + "  |   |\n"
        + "      |\n"
        + "      |\n"
        + "      |\n"
        + "      |\n"
        + "=========",
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + "      |\n"
        + "      |\n"
        + "      |\n"
        + "=========",
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + "  |   |\n"
        + "      |\n"
        + "      |\n"
        + "=========",
        "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|   |\n"
        + "      |\n"
        + "      |\n"
        + "=========", "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|\\  |\n"
        + "      |\n"
        + "      |\n"
        + "=========", "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|\\  |\n"
        + " /    |\n"
        + "      |\n"
        + "=========", "  +---+\n"
        + "  |   |\n"
        + "  O   |\n"
        + " /|\\  |\n"
        + " / \\  |\n"
        + "      |\n"
        + "========="};

    public void printHeader() {
        System.out.println(HANGMAN_HEADER);
        System.out.println(WELCOME);
    }

    public void printGallows(int errorsQuantity) {
        if (errorsQuantity < 0 || errorsQuantity >= GALLOWS_STAGES_ARRAY.length) {
            System.out.println("Ошибка: состояние виселицы не определено");
            return;
        }
        System.out.println();
        System.out.println(GALLOWS_STAGES_ARRAY[errorsQuantity]);
        System.out.println();
    }

    public void printWordMask(String displayableWordMask) {
        System.out.println(displayableWordMask);
    }

    public void printRequestForLetter() {
        System.out.print(REQUEST_FOR_LETTER + "  ");
    }

    public void printCorrectLetterMessage() {
        System.out.println(LETTER_GUESSED);
    }

    public void printWrongLetterMessage() {
        System.out.println(WRONG_LETTER);
    }

    public void printAlreadyUsedLetterMessage() {
        System.out.println(ALREADY_USED_LETTER);
    }

    public void printBlankInputMessage() {
        System.out.print(BLANK_INPUT + "\n");
    }

    public void printEnterYesOrNoMessage() {
        System.out.print(ENTER_YES_OR_NO + "  ");
    }

    public void printOnlyYesOrNoMessage() {
        System.out.print(ENTER_Y_OR_N_ONLY + "  ");
    }

    public void printNotOneLetterMessage() {
        System.out.println(ONLY_ONE_LETTER_ALLOWED);
    }

    public void printNotRussianLetterMessage() {
        System.out.println(ONLY_RUSSIAN_LETTER_ALLOWED);
    }

    public void printUsedLetters(List<Character> usedLetters) {
        StringBuilder sb = new StringBuilder();
        for (char ch : usedLetters) {
            sb.append(ch + " ");
        }
        System.out.print(USED_LETTERS_LIST + " " + sb.toString() + "\n");
    }

    public void printWinMessage(String word) {
        System.out.println();
        System.out.println(VICTORY);
        System.out.println(USER_WINS);
        System.out.println(SECRET_WORD_USED + " " + word);
    }

    public void printLostMessage(String word) {
        printGallows(6);
        System.out.println(USER_LOST);
        System.out.println(SECRET_WORD_USED + " " + word);
    }

    public void printGoodByeMessage() {
        System.out.println(GOOD_BYE);
    }
}
