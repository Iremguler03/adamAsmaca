package com.example.oyun;  // Uygulama paketi tanımlanır

import android.os.Bundle;  // Android Bundle sınıfını kullanabilmek için gerekli import
import android.view.View;  // Android View sınıfını kullanabilmek için gerekli import
import android.widget.Button;  // Button sınıfını kullanabilmek için gerekli import
import android.widget.ImageView;  // ImageView sınıfını kullanabilmek için gerekli import
import android.widget.TextView;  // TextView sınıfını kullanabilmek için gerekli import
import androidx.appcompat.app.AppCompatActivity;  // AppCompatActivity sınıfını kullanabilmek için gerekli import
import androidx.constraintlayout.widget.ConstraintLayout;  // ConstraintLayout sınıfını kullanabilmek için gerekli import
import androidx.core.content.ContextCompat;  // ContextCompat sınıfını kullanabilmek için gerekli import
import androidx.core.view.ViewCompat;  // ViewCompat sınıfını kullanabilmek için gerekli import

// GameActivity sınıfı, oyununun ana aktivitesini temsil eder
public class GameActivity extends AppCompatActivity {

    private GameManager gameManager = new GameManager();  // Oyun yöneticisi sınıfı oluşturulur

    // XML dosyasındaki arayüz elemanları tanımlanır
    private TextView wordTextView;
    private TextView lettersUsedTextView;
    private ImageView imageView;
    private TextView gameLostTextView;
    private TextView gameWonTextView;
    private Button newGameButton;
    private ConstraintLayout lettersLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);  // activity_game.xml dosyasındaki layout'u bağlar

        // XML dosyasındaki elemanlar Java sınıfındaki değişkenlere atanır
        imageView = findViewById(R.id.imageView);
        wordTextView = findViewById(R.id.wordTextView);
        lettersUsedTextView = findViewById(R.id.lettersUsedTextView);
        gameLostTextView = findViewById(R.id.gameLostTextView);
        gameWonTextView = findViewById(R.id.gameWonTextView);
        newGameButton = findViewById(R.id.newGameButton);
        lettersLayout = findViewById(R.id.lettersLayout);

        // Yeni oyun başlatma butonuna tıklanma dinleyicisi eklenir
        newGameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startNewGame();  // Yeni oyun başlatma metodu çağrılır
            }
        });

        GameState gameState = gameManager.startNewGame();  // Oyun başlatılır
        updateUI(gameState);  // Arayüz güncellenir

        // Harf seçim layout'undaki TextView elemanlarına tıklanma dinleyicisi eklenir
        for (int i = 0; i < lettersLayout.getChildCount(); i++) {
            View letterView = lettersLayout.getChildAt(i);
            if (letterView instanceof TextView) {
                final TextView textView = (TextView) letterView;
                textView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        GameState gameState = gameManager.play(textView.getText().charAt(0));  // Harf oynanır
                        updateUI(gameState);  // Arayüz güncellenir
                        textView.setVisibility(View.GONE);  // Seçilen harf görünmez yapılır
                    }
                });
            }
        }
    }

    // Oyun durumuna göre arayüzü güncelleyen metot
    private void updateUI(GameState gameState) {
        if (gameState instanceof GameState.Lost) {
            showGameLost(((GameState.Lost) gameState).getWordToGuess());  // Oyun kaybedildiyse durumu göster
        } else if (gameState instanceof GameState.Running) {
            GameState.Running runningState = (GameState.Running) gameState;
            wordTextView.setText(runningState.getUnderscoreWord());  // Oyun devam ediyorsa kelime durumunu göster
            lettersUsedTextView.setText("Letters used: " + runningState.getLettersUsed());  // Kullanılan harfleri göster
            imageView.setImageDrawable(ContextCompat.getDrawable(this, runningState.getDrawable()));  // Duruma uygun resmi göster
        } else if (gameState instanceof GameState.Won) {
            showGameWon(((GameState.Won) gameState).getWordToGuess());  // Oyun kazanıldıysa durumu göster
        }
    }

    // Oyun kaybedildi durumunu gösteren metot
    private void showGameLost(String wordToGuess) {
        wordTextView.setText(wordToGuess);
        gameLostTextView.setVisibility(View.VISIBLE);
        imageView.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.game7));
        lettersLayout.setVisibility(View.GONE);
    }

    // Oyun kazanıldı durumunu gösteren metot
    private void showGameWon(String wordToGuess) {
        wordTextView.setText(wordToGuess);
        gameWonTextView.setVisibility(View.VISIBLE);
        lettersLayout.setVisibility(View.GONE);
    }

    // Yeni oyun başlatan metot
    private void startNewGame() {
        gameLostTextView.setVisibility(View.GONE);
        gameWonTextView.setVisibility(View.GONE);
        GameState gameState = gameManager.startNewGame();
        lettersLayout.setVisibility(View.VISIBLE);

        // Harf seçim layout'undaki TextView elemanlarını görünür yap
        for (int i = 0; i < lettersLayout.getChildCount(); i++) {
            lettersLayout.getChildAt(i).setVisibility(View.VISIBLE);
        }

        updateUI(gameState);  // Arayüz güncellenir
    }
}
