package com.example.gomart;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailProdukActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_produk);

        // Menemukan ID harga coret
        TextView tvHargaCoret = findViewById(R.id.tvHargaCoret);
        if (tvHargaCoret != null) {
            tvHargaCoret.setPaintFlags(tvHargaCoret.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        // Tombol Kembali
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Navigasi ke Pembayaran (Gunakan ID yang baru diperbaiki di XML)
        findViewById(R.id.btnBeliSekarang).setOnClickListener(v -> {
            Intent intent = new Intent(DetailProdukActivity.this, PembayaranActivity.class);
            startActivity(intent);
        });
    }
}