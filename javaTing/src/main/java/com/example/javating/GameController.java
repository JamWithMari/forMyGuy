package com.example.javating;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameController {

    private GameModel model;
    private WordCache cache;

    @FXML private ImageView imageView;
    @FXML private Label wordLabel;
    @FXML private TextField guessField;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {
        cache = WordCache.load();
        startNewGame();
    }

    private void startNewGame() {
        List<String> words = new ArrayList<>(cache.getAllWords());
        if (words.isEmpty()) {
            messageLabel.setText("No cached words available.");
            return;
        }

        // Pick a random word
        String selectedWord = words.get(new Random().nextInt(words.size()));
        WordData data = cache.getWordData(selectedWord);
        if (data == null || data.getImagePaths().isEmpty()) {
            messageLabel.setText("Missing image for selected word.");
            return;
        }

        String imagePath = data.getImagePaths().get(0);
        model = new GameModel(selectedWord, imagePath);

        // Update UI
        imageView.setImage(new Image(new File(imagePath).toURI().toString()));
        wordLabel.setText(model.getBlanks());
        messageLabel.setText("");
        guessField.clear();
    }

    @FXML
    private void handleGuess() {
        String guess = guessField.getText().trim();
        if (guess.isEmpty()) return;

        if (model.checkGuess(guess)) {
            messageLabel.setText("✅ Correct! You win!");
            wordLabel.setText(model.getWord());
        } else if (model.getGuessesLeft() > 0) {
            messageLabel.setText("Incorrect! " + model.getGuessesLeft() + " guesses left.");
        } else {
            messageLabel.setText("Game over! The word was: " + model.getWord());
            wordLabel.setText(model.getWord());
        }

        guessField.clear();
    }

    @FXML
    private void restartGame() {
        startNewGame();
    }
}