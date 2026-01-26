package hangman;

public class SecretWord {

    private final String secretWord;
    private final char[] secretWordAsArray;
    private final char[] wordMask;

    public SecretWord(String secretWord) {
        this.secretWord = secretWord;
        this.secretWordAsArray = secretWord.toCharArray();
        this.wordMask = createWordMask(secretWord);
    }

    private char[] createWordMask(String secretWord) {
        char[] wordMaskArray = new char[secretWord.length()];
        for (int i = 0; i < wordMaskArray.length; i++) {
            wordMaskArray[i] = '*';
        }
        return wordMaskArray;
    }

    public boolean isWordCompletelyGuessed() {
        for (char c : wordMask) {
            if (c == '*') {
                return false;
            }
        }
        return true;
    }

    public boolean checkLetterInWord(char letter) {
        boolean isPresent = false;
        for (int i = 0; i < secretWordAsArray.length; i++) {
            if (secretWordAsArray[i] == letter) {
                wordMask[i] = secretWordAsArray[i];
                isPresent = true;
            }
        }
        return isPresent;
    }

    public String returnWordMaskToDisplay() {
        StringBuilder sb = new StringBuilder();
        for (char ch : wordMask) {
            sb.append(ch + " ");
        }
        return sb.toString();
    }
}
