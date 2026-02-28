package hangman;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dictionary {

    private final int MIN_WORDS_LENGTH = 5;
    private final List<String> gameDictionary;
    Random random = new Random();

    public Dictionary() throws IOException {
        this.gameDictionary = prepareDictionary();
    }

    private List<String> prepareDictionary() throws IOException {
        Path path = Paths.get("dictionary.txt");

        List<String> temporaryDictionary = Files.readAllLines(path);
        List<String> filteredDictionary = new ArrayList<>();

        for (String s : temporaryDictionary) {
            if (s.length() >= MIN_WORDS_LENGTH) {
                filteredDictionary.add(s);
            }
        }
        return filteredDictionary;
    }

    public String selectSecretWord() {
        int randomNumber = random.nextInt(gameDictionary.size());
        return gameDictionary.get(randomNumber).toUpperCase();
    }
}
