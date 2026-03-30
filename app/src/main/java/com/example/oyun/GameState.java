package com.example.oyun;

// GameState sınıfı, oyun durumlarını temsil eden soyut bir sınıftır.
public abstract class GameState {

    // Oyunun devam etmekte olduğu durumu temsil eden alt sınıf
    public static final class Running extends GameState {
        private final String lettersUsed;  // Kullanılan harfleri içeren metin
        private final String underscoreWord;  // Alt çizgili kelimeyi içeren metin
        private final int drawable;  // Duruma uygun görsel kaynağın referans numarası

        // Running sınıfının kurucu metodu
        public Running(String lettersUsed, String underscoreWord, int drawable) {
            this.lettersUsed = lettersUsed;
            this.underscoreWord = underscoreWord;
            this.drawable = drawable;
        }

        // Kullanılan harfleri döndüren metot
        public String getLettersUsed() {
            return lettersUsed;
        }

        // Alt çizgili kelimeyi döndüren metot
        public String getUnderscoreWord() {
            return underscoreWord;
        }

        // Duruma uygun görsel kaynağın referans numarasını döndüren metot
        public int getDrawable() {
            return drawable;
        }
    }

    // Oyunun kaybedildiği durumu temsil eden alt sınıf
    public static final class Lost extends GameState {
        private final String wordToGuess;  // Tahmin edilmesi gereken kelime

        // Lost sınıfının kurucu metodu
        public Lost(String wordToGuess) {
            this.wordToGuess = wordToGuess;
        }

        // Tahmin edilmesi gereken kelimeyi döndüren metot
        public String getWordToGuess() {
            return wordToGuess;
        }
    }

    // Oyunun kazanıldığı durumu temsil eden alt sınıf
    public static final class Won extends GameState {
        private final String wordToGuess;  // Kazanılan durumdaki kelime

        // Won sınıfının kurucu metodu
        public Won(String wordToGuess) {
            this.wordToGuess = wordToGuess;
        }

        // Kazanılan durumdaki kelimeyi döndüren metot
        public String getWordToGuess() {
            return wordToGuess;
        }
    }
}
