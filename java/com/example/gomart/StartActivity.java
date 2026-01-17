package com.example.gomart;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class StartActivity extends BaseActivity {

    private Button btnMulai;
    private TextView tvWelcome;
    private ImageView imgFlag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        // 1. Inisialisasi View
        btnMulai = findViewById(R.id.btnMulai);
        tvWelcome = findViewById(R.id.tvWelcome);
        imgFlag = findViewById(R.id.imgFlag);

        // 2. Set Tampilan Awal (Default Indo)
        setDefaultUI();

        // 3. Cek Izin dan Deteksi Lokasi
        checkLocationPermission();

        // 4. Navigasi ke Login
        btnMulai.setOnClickListener(v -> {
            Intent intent = new Intent(StartActivity.this, LoginActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }

    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 100);
        } else {
            startLocationDetection();
        }
    }

    private void startLocationDetection() {
        detectLocation(new LocationCallback() {
            @Override
            public void onSuccess(String countryCode) {
                if ("US".equalsIgnoreCase(countryCode)) {
                    // Paksa sistem menggunakan folder values-en
                    setAppLocale("en");

                    // Update UI: Gambar dari drawable dan Teks dari strings.xml (English)
                    imgFlag.setImageResource(R.drawable.ic_usa);
                    tvWelcome.setText(R.string.welcome_text);
                    btnMulai.setText(R.string.btn_start);
                } else {
                    // Jika bukan US, pastikan kembali ke bahasa Indonesia
                    setAppLocale("in");
                    setDefaultUI();
                }
            }

            @Override
            public void onFailed() {
                setDefaultUI();
            }

            @Override
            public void onPermissionDenied() {
                setDefaultUI();
            }
        });
    }

    private void setDefaultUI() {
        // Mengambil teks dari values/strings.xml (Default)
        tvWelcome.setText(R.string.welcome_text);
        btnMulai.setText(R.string.btn_start);
        imgFlag.setImageResource(R.drawable.ic_bendera);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 100 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            startLocationDetection();
        } else {
            Toast.makeText(this, "Menggunakan setelan wilayah default.", Toast.LENGTH_SHORT).show();
            setDefaultUI();
        }
    }
}