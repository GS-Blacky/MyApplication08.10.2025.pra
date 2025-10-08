package com.example.myapplication08102025pra;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button zatwierdz;
    private Button onOff;

    private EditText nrProg;
    private TextView nrPra;
    private TextView onOffStat;

    private boolean onOffStatBool = false;
    private String casheNrProg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        zatwierdz = findViewById(R.id.zatwierdz);
        onOff = findViewById(R.id.onOff);

        nrProg = findViewById(R.id.nrProg);
        nrPra = findViewById(R.id.nrPra);
        onOffStat = findViewById(R.id.OnOffStat);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        zatwierdz.setOnClickListener(v -> {
            casheNrProg = String.valueOf(nrProg.getText());
            if(Integer.parseInt(casheNrProg) <= 12 && Integer.parseInt(casheNrProg) >= 1){
                nrPra.setText("Numer Prania: " + casheNrProg);
            }
            else {
                nrPra.setText("Numer Prania: Nie Wybrano");
            }
        });

        onOff.setOnClickListener(v -> {
            if ( onOffStatBool == false){
                onOffStatBool = true;
                onOffStat.setText("Odkurzacz wlaczony");
                onOff.setText("Wylacz");
            }
            else {
                onOffStatBool = false;
                onOffStat.setText("Odkurzacz wylaczony");
                onOff.setText("Wlacz");
            }
        });
    }
}