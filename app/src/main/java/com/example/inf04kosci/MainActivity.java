package com.example.inf04kosci;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Button buttonRzut;
    ImageView imageView1,imageView2,imageView3,imageView4,imageView5;
    TextView textViewSuma;

    public ArrayList<Integer> zdjeciaKosci;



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

        zdjeciaKosci = new ArrayList<>();
        zdjeciaKosci.add(R.drawable.kosc0);
        zdjeciaKosci.add(R.drawable.kosc1);
        zdjeciaKosci.add(R.drawable.kosc2);
        zdjeciaKosci.add(R.drawable.kosc3);
        zdjeciaKosci.add(R.drawable.kosc4);
        zdjeciaKosci.add(R.drawable.kosc5);
        zdjeciaKosci.add(R.drawable.kosc6);


        buttonRzut = findViewById(R.id.buttonRzut);
        imageView1 = findViewById(R.id.imageView1);
        imageView2 = findViewById(R.id.imageView2);
        imageView3 = findViewById(R.id.imageView3);
        imageView4 = findViewById(R.id.imageView4);
        imageView5 = findViewById(R.id.imageView5);
        textViewSuma = findViewById(R.id.textViewSumaOczek);

        Kosc kosc1 = new Kosc();
        Kosc kosc2 = new Kosc();
        Kosc kosc3 = new Kosc();
        Kosc kosc4 = new Kosc();
        Kosc kosc5 = new Kosc();

        buttonRzut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                kosc1.rzutKosci();
                kosc2.rzutKosci();
                kosc3.rzutKosci();
                kosc4.rzutKosci();
                kosc5.rzutKosci();

                int suma = kosc1.liczbaOczek +kosc2.liczbaOczek+kosc3.liczbaOczek+kosc4.liczbaOczek+kosc5.liczbaOczek;
                textViewSuma.setText(String.valueOf(suma));

                imageView1.setImageResource(zdjeciaKosci.get(kosc1.getIdZdjecia()));
                imageView2.setImageResource(zdjeciaKosci.get(kosc2.getIdZdjecia()));
                imageView3.setImageResource(zdjeciaKosci.get(kosc3.getIdZdjecia()));
                imageView4.setImageResource(zdjeciaKosci.get(kosc4.getIdZdjecia()));
                imageView5.setImageResource(zdjeciaKosci.get(kosc5.getIdZdjecia()));

            }
        });
        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageView1.setAlpha(50);
                kosc1.blokuj();
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageView2.setAlpha(50);
                kosc2.blokuj();
            }
        });
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageView3.setAlpha(50);
                kosc3.blokuj();
            }
        });
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageView4.setAlpha(50);
                kosc4.blokuj();
            }
        });
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                imageView5.setAlpha(50);
                kosc5.blokuj();
            }
        });




    }
}