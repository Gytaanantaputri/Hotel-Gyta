package com.example.simulasibillhotelgyta;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SimulasiActivityGyta extends AppCompatActivity {

    EditText edtNama, edtLama, edtBiaya;
    Spinner spKamar;
    Button btnHitung;
    DatabaseHelperGyta dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulasi_gyta);

        edtNama = findViewById(R.id.edtNamaGyta);
        edtLama = findViewById(R.id.edtLamaGyta);
        edtBiaya = findViewById(R.id.edtBiayaGyta);
        spKamar = findViewById(R.id.spKamarGyta);
        btnHitung = findViewById(R.id.btnHitungGyta);

        dbHelper = new DatabaseHelperGyta(this);

        btnHitung.setOnClickListener(v -> {

            String nama = edtNama.getText().toString();
            int lama = Integer.parseInt(edtLama.getText().toString());
            int biayaLain = Integer.parseInt(edtBiaya.getText().toString());
            String kamar = spKamar.getSelectedItem().toString();

            int tarif = 0;
            if (kamar.equals("Standard Room")) tarif = 250000;
            if (kamar.equals("Deluxe Room")) tarif = 350000;
            if (kamar.equals("Suite Room")) tarif = 450000;

            int kotor = tarif * lama;
            int diskon = (kotor > 750000) ? kotor * 10 / 100 : 0;
            int pajak = kotor * 10 / 100;
            int bersih = (kotor - diskon) + pajak + biayaLain;

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            db.execSQL("INSERT INTO bill_hotel VALUES(null,'" +
                    nama + "'," + lama + ",'" + kamar + "'," +
                    biayaLain + "," + kotor + "," + diskon + "," + bersih + ")");

            Intent i = new Intent(this, HasilActivityGyta.class);
            i.putExtra("nama", nama);
            i.putExtra("lama", lama);
            i.putExtra("kamar", kamar);
            i.putExtra("biaya", biayaLain);
            i.putExtra("kotor", kotor);
            i.putExtra("diskon", diskon);
            i.putExtra("bersih", bersih);
            startActivity(i);
        });
    }
}
