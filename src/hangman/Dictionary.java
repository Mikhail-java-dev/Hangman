package hangman;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dictionary {

    private final List<String> gameDictionary;

    public Dictionary() throws IOException {
        this.gameDictionary = prepareDictionary();
    }

    private List<String> prepareDictionary() throws IOException {
        Path path = Paths.get("dictionary.txt");

        List<String> temporaryDictionary = Files.readAllLines(path);
        List<String> filteredDictionary = new ArrayList<>();

        for (String s : temporaryDictionary) {
            if (s.length() >= 5) {
                filteredDictionary.add(s);
            }
        }
        return filteredDictionary;
    }

    public String selectSecretWord() {
        Random random = new Random();
        int randomNumber = random.nextInt(gameDictionary.size());
        String word = gameDictionary.get(randomNumber).toUpperCase();
        return word;
    }
}
