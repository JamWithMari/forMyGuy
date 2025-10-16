package com.example.javating;

public class GameModel {
    private String currentWord;     // The word the user is trying to guess
    private String imagePath;       // Path to the image associated with the word
    private int guessesLeft = 3;    // Number of guesses remaining

    // Constructor initializes the word and image
    public GameModel(String word, String imagePath) {
        this.currentWord = word.toLowerCase();  // Normalize for comparison
        this.imagePath = imagePath;
    }

    // Returns the image path
    public String getImagePath() {
        return imagePath;
    }

    // Returns how many guesses are left
    public int getGuessesLeft() {
        return guessesLeft;
    }

    // Checks if the user's guess matches the word
    public boolean checkGuess(String guess) {
        if (guess.toLowerCase().equals(currentWord)) {
            return true;  // Correct guess
        } else {
            guessesLeft--;  // Incorrect guess, decrement attempts
            return false;
        }
    }

    // Returns the word as blanks (e.g., "_ _ _ _")
    public String getBlanks() {
        return "_ ".repeat(currentWord.length()).trim();
    }

    // Returns the actual word
    public String getWord() {
        return currentWord;
    }

    // Resets the game with a new word and image
    public void reset(String newWord, String newImagePath) {
        this.currentWord = newWord.toLowerCase();
        this.imagePath = newImagePath;
        this.guessesLeft = 3;
    }
}