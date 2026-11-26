package com.example.a3zad;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button1, button2, button3, button4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button1 = findViewById(R.id.button_1);
        button2 = findViewById(R.id.button_2);
        button3 = findViewById(R.id.button_3);
        button4 = findViewById(R.id.button_4);

        button1.setOnClickListener(v -> {
            Toast.makeText(this, "кнопка номер 1 нажата", Toast.LENGTH_SHORT).show();
        });

        button2.setOnClickListener(v -> {
            Toast.makeText(this, "кнопка номер 2 нажата", Toast.LENGTH_LONG).show();
        });

        button3.setOnClickListener(v -> showDialog());

        button4.setOnClickListener(v -> showTest());
    }
    private void showDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("кнопка 3");
        builder.setIcon(R.drawable.test_icon);
        builder.setMessage("Вы хотите изменить цвет текста кнопок?");

        builder.setPositiveButton("да", (dialog, which) -> {
            button1.setTextColor(Color.RED);
            button2.setTextColor(Color.RED);
            button3.setTextColor(Color.RED);
            button4.setTextColor(Color.RED);
        });

        builder.setNegativeButton("отмена", (dialog, which) -> {
            Toast.makeText(this, "Окно закрыто", Toast.LENGTH_SHORT).show();
        });

        builder.show();
    }

    private void showTest() {

        String[] animals = {
                "Корова",
                "Лошадь",
                "Лев",
                "Кролик",
                "Волк",
                "Слон",
                "Жираф"
        };

        boolean[] correctAnswers = {
                true, true, false, true, false, true, true
        };

        boolean[] selectedAnswers = new boolean[animals.length];

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Выберите травоядных животных");

        builder.setMultiChoiceItems(animals, selectedAnswers, (dialog, which, isChecked) -> {
            selectedAnswers[which] = isChecked;
        });

        builder.setPositiveButton("Проверить", (dialog, which) -> {

            boolean correct = true;

            for (int i = 0; i < animals.length; i++) {
                if (selectedAnswers[i] != correctAnswers[i]) {
                    correct = false;
                    break;
                }
            }

            if (correct) {
                Toast.makeText(this, "Все верно!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Неверный ответ!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Отмена", (dialog, which) -> {
            dialog.dismiss();
        });

        builder.show();
    }
}