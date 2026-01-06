package com.example.simulasibillhotelgyta;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HasilActivityGyta extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_hasil_gyta);

        TextView t = findViewById(R.id.txtHasilGyta);
        t.setText(
                "Nama : " + getIntent().getStringExtra("nama") +
                        "\nLama : " + getIntent().getIntExtra("lama",0) +
                        "\nKamar : " + getIntent().getStringExtra("kamar") +
                        "\nBiaya Lain : " + getIntent().getIntExtra("biaya",0) +
                        "\nKotor : " + getIntent().getIntExtra("kotor",0) +
                        "\nDiskon : " + getIntent().getIntExtra("diskon",0) +
                        "\nBersih : " + getIntent().getIntExtra("bersih",0)
        );
    }
}
