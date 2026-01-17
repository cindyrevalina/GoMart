package com.example.gomart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends BaseActivity {

    private TextView tvGreeting;
    private ImageView imgFlag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inisialisasi View
        tvGreeting = findViewById(R.id.tvGreeting);
        imgFlag = findViewById(R.id.imgFlag);

        // 2. Set Tampilan Utama
        // Karena deteksi sudah dilakukan di StartActivity,
        // di sini kita hanya memanggil string resource yang otomatis menyesuaikan bahasa sistem.
        updateUI();

        // 3. Jalankan Navigasi
        setupNavigation();
    }

    private void updateUI() {
        // Menggunakan R.string.greeting_user yang akan otomatis berubah
        // antara Indo/Inggris mengikuti konfigurasi yang didapat sebelumnya.
        tvGreeting.setText(R.string.greeting_user);

        // Catatan: Jika ingin bendera tetap berubah otomatis di sini,
        // Anda bisa mengambil data dari SharedPreferences yang disimpan di StartActivity.
    }

    private void setupNavigation() {
        // Navigasi ke kategori Supermarket
        View catSupermarket = findViewById(R.id.cat_supermarket);
        if (catSupermarket != null) {
            catSupermarket.setOnClickListener(v ->
                    startActivity(new Intent(this, SupermarketActivity.class)));
        }

        // Tombol Back (jika ada)
        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }
}