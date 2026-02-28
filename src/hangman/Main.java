package hangman;

import java.io.IOException;

public class Main {

    public static void main (String[] args) {
        try {
            Dictionary dictionary = new Dictionary();
            Renderer renderer = new Renderer();
            InputHandler inputHandler = new InputHandler(renderer);
            Game game = new Game(dictionary, renderer, inputHandler);
            game.startGame();
        } catch (IOException ex) {
            System.err.println("Критическая ошибка: не удалось загрузить словарь для игры.");
            System.err.println("Details: game dictionary could not be loaded - " + ex.getMessage());
            System.exit(1);
        }
    }
}
