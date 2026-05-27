package com.example.kalkulator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Kalkulator_Princess extends AppCompatActivity {
    private EditText etNilaiA, etNilaiB;
    private Button btnTambah, btnKali, btnBagi;
    private TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_kalkulator_princess);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inisialisasi sesuai dengan entitas di activity_kalkulator_princess.xml
        etNilaiA = findViewById(R.id.etNilaiA);
        etNilaiB = findViewById(R.id.etNilaiB);
        btnTambah = findViewById(R.id.btnTambah);
        btnKali = findViewById(R.id.btnKali);
        btnBagi = findViewById(R.id.btnBagi);
        tvHasil = findViewById(R.id.tvHasil);

        btnTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a, b, hasil;
                a = Integer.parseInt(etNilaiA.getText().toString());
                b = Integer.parseInt(etNilaiB.getText().toString());
                hasil = a + b;
                tvHasil.setText(Integer.toString(hasil));
            }
        });

        btnKali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a, b, hasil;
                a = Integer.parseInt(etNilaiA.getText().toString());
                b = Integer.parseInt(etNilaiB.getText().toString());
                hasil = a * b;
                tvHasil.setText(Integer.toString(hasil));
            }
        });

        btnBagi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a, b, hasil;
                a = Integer.parseInt(etNilaiA.getText().toString());
                b = Integer.parseInt(etNilaiB.getText().toString());
                hasil = a / b;
                tvHasil.setText(Integer.toString(hasil));
            }
        });
    }
}
