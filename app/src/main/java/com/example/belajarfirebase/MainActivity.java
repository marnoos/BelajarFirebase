package com.example.belajarfirebase;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class MainActivity extends AppCompatActivity {
    private EditText etInputData;
    private Button btnSimpan;
    private TextView tvHasilData;

    private DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // inisasi ui
        etInputData = findViewById(R.id.etInputData);
        btnSimpan = findViewById(R.id.btnSimpan);
        tvHasilData = findViewById(R.id.tvHasilData);

        databaseRef = FirebaseDatabase.getInstance().getReference("pesan_utama");

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String teks = etInputData.getText().toString().trim();
                if (!teks.isEmpty()) {
                    databaseRef.setValue(teks);
                    Toast.makeText(MainActivity.this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                    etInputData.setText("");
                } else {
                    etInputData.setError("Tidak boleh Kosong");
                }
            }
        });
        databaseRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot){
                if (snapshot.exists()){
                    String dataTerbaru=snapshot.getValue(String.class);
                    tvHasilData.setText(dataTerbaru);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error){
                Toast.makeText(MainActivity.this, "Gagal memuat data: "+ error.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });
    }
}