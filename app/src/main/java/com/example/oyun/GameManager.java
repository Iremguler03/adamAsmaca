package com.example.oyun;

// GameManager sınıfı, oyunun işleyişini yöneten sınıftır.

import java.util.ArrayList;
import java.util.List;
import kotlin.random.Random;

public class GameManager {

    private String lettersUsed = "";  // Kullanılan harfleri tutan string
    private String underscoreWord;  // Alt çizgili kelimeyi tutan string
    private String wordToGuess;  // Tahmin edilmesi gereken kelime
    private final int maxTries = 7;  // Maksimum tahmin hakkı
    private int currentTries = 0;  // Şu ana kadar yapılan tahmin sayısı
    private int drawable = R.drawable.game0;  // Duruma uygun görsel kaynağın referans numarası

    // Yeni bir oyun başlatan metot
    public GameState startNewGame() {
        lettersUsed = "";
        currentTries = 0;
        drawable = R.drawable.game7;
        int randomIndex = Random.Default.nextInt(0, GameConstants.words.size());
        wordToGuess = GameConstants.words.get(randomIndex);
        generateUnderscores(wordToGuess);
        return getGameState();
    }

    // Kelimenin her harfini alt çizgiyle değiştiren metot
    public void generateUnderscores(String word) {
        StringBuilder sb = new StringBuilder();
        for (char character : word.toCharArray()) {
            if (character == '/') {
                sb.append('/');
            } else {
                sb.append("_");
            }
        }
        underscoreWord = sb.toString();
    }

    // Kullanıcının harf tahminini işleyen metot
    public GameState play(char letter) {
        // Eğer harf daha önce kullanıldıysa, oyun durumunu güncellemeden mevcut durumu döndür
        if (lettersUsed.contains(String.valueOf(letter))) {
            return new GameState.Running(lettersUsed, underscoreWord, drawable);
        }

        // Kullanılan harflere ekleyerek güncelle
        lettersUsed += letter;
        List<Integer> indexes = new ArrayList<>();

        // Tahmin edilen kelimenin her harfini kontrol et
        for (int index = 0; index < wordToGuess.length(); index++) {
            char character = wordToGuess.charAt(index);
            if (Character.toLowerCase(character) == Character.toLowerCase(letter)) {
                indexes.add(index);
            }
        }

        StringBuilder finalUnderscoreWord = new StringBuilder(underscoreWord);

        // Tahmin edilen harfi doğru konumlara yerleştir
        for (int index : indexes) {
            finalUnderscoreWord.setCharAt(index, letter);
        }

        // Eğer tahmin edilen harf yoksa, tahmin hakkını azalt
        if (indexes.isEmpty()) {
            currentTries++;
        }

        underscoreWord = finalUnderscoreWord.toString();
        return getGameState();  // Güncellenmiş oyun durumunu döndür
    }

    // Asıl görsele uygun görsel kaynağını döndüren yardımcı metot
    private int getHangmanDrawable() {
        switch (currentTries) {
            case 0:
                return R.drawable.game0;
            case 1:
                return R.drawable.game1;
            case 2:
                return R.drawable.game2;
            case 3:
                return R.drawable.game3;
            case 4:
                return R.drawable.game4;
            case 5:
                return R.drawable.game5;
            case 6:
                return R.drawable.game6;
            case 7:
                return R.drawable.game7;
            default:
                return R.drawable.game7;
        }
    }

    // Oyun durumunu kontrol eden ve uygun GameState nesnesini döndüren metot
    private GameState getGameState() {
        // Eğer alt çizgili kelime, tahmin edilmesi gereken kelimeye eşitse, kazanılan durumu döndür
        if (underscoreWord.equalsIgnoreCase(wordToGuess)) {
            return new GameState.Won(wordToGuess);
        }

        // Eğer tahmin hakkı dolmuşsa, kaybedilen durumu döndür
        if (currentTries == maxTries) {
            return new GameState.Lost(wordToGuess);
        }

        // Eğer oyun devam ediyorsa, mevcut durumu döndür
        drawable = getHangmanDrawable();
        return new GameState.Running(lettersUsed, underscoreWord, drawable);
    }
}
