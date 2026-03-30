package com.example.oyun;  // Uygulama paketi tanımlanır

import android.content.Intent;  // Android Intent sınıfını kullanabilmek için gerekli import
import android.os.Bundle;  // Android Bundle sınıfını kullanabilmek için gerekli import
import com.google.android.material.floatingactionbutton.FloatingActionButton;  // FloatingActionButton sınıfını kullanabilmek için gerekli import
import com.google.android.material.snackbar.Snackbar;  // Snackbar sınıfını kullanabilmek için gerekli import
import androidx.appcompat.app.AppCompatActivity;  // AppCompatActivity sınıfını kullanabilmek için gerekli import
import android.view.Menu;  // Android Menu sınıfını kullanabilmek için gerekli import
import android.view.MenuItem;  // Android MenuItem sınıfını kullanabilmek için gerekli import
import android.view.View;  // Android View sınıfını kullanabilmek için gerekli import
import android.widget.Button;  // Button sınıfını kullanabilmek için gerekli import

// MainActivity sınıfı, uygulamanın ana aktivitesini temsil eder
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);  // activity_main.xml dosyasındaki layout'u bağlar

        Button playButton = findViewById(R.id.playButton);  // XML dosyasındaki playButton'ı Java'da bulur

        // playButton'a tıklanma dinleyicisi ekler
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Yeni bir Intent oluşturarak GameActivity'e geçiş yapar
                Intent intent = new Intent(MainActivity.this, GameActivity.class);
                startActivity(intent);  // Oluşturulan Intent'i kullanarak yeni aktiviteye geçiş yapar
            }
        });
    }
}
