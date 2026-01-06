package com.example.simulasibillhotelgyta;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivityGyta extends AppCompatActivity {

    ImageView iconSimulasi, iconPetunjuk, iconTentang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_gyta);

        iconSimulasi = findViewById(R.id.iconSimulasiGyta);
        iconPetunjuk = findViewById(R.id.iconPetunjukGyta);
        iconTentang = findViewById(R.id.iconTentangGyta);

        iconSimulasi.setOnClickListener(v ->
                startActivity(new Intent(this, SimulasiActivityGyta.class)));

        iconPetunjuk.setOnClickListener(v ->
                startActivity(new Intent(this, PetunjukActivityGyta.class)));

        iconTentang.setOnClickListener(v ->
                startActivity(new Intent(this, TentangActivityGyta.class)));
    }
}
