package com.example.gomart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SupermarketActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_supermarket);

        findViewById(R.id.btnBackSupermarket).setOnClickListener(v -> finish());

        // --- SETUP MENU KATEGORI BULAT ---
        setupMenuBulat(R.id.menu_sayur, "Sayuran", R.drawable.ic_sayur);
        setupMenuBulat(R.id.menu_minuman, "Minuman", R.drawable.ic_minuman);
        setupMenuBulat(R.id.menu_obat, "Siaga Obat", R.drawable.ic_obat);
        setupMenuBulat(R.id.menu_cemilan, "Cemilan", R.drawable.ic_cemilan);
        setupMenuBulat(R.id.menu_buah, "Buah-buahan", R.drawable.ic_buah);

        // --- SETUP GRID PRODUK ---
        setupProduk(R.id.produk_1, "Nanas", "Rp.10.000", R.drawable.ic_nanas);

        // Setup Khusus Telor dengan navigasi ke Detail
        setupProduk(R.id.produk_2, "Telor", "Rp.15.000", R.drawable.ic_telur);
        findViewById(R.id.produk_2).setOnClickListener(v -> {
            Intent intent = new Intent(SupermarketActivity.this, DetailProdukActivity.class);
            startActivity(intent);
        });

        setupProduk(R.id.produk_3, "Beras pulen", "Rp.18.000", R.drawable.beras);
        setupProduk(R.id.produk_4, "Daging ayam", "Rp.30.000", R.drawable.ayam);
        setupProduk(R.id.produk_5, "Daging Sapi", "Rp.40.000", R.drawable.sapi);
        setupProduk(R.id.produk_6, "Minyak Goreng", "Rp.38.000", R.drawable.minyak);
    }

    private void setupMenuBulat(int includeId, String nama, int imageRes) {
        View layout = findViewById(includeId);
        if (layout != null) {
            TextView tvMenu = layout.findViewById(R.id.tvMenuBulat);
            ImageView imgMenu = layout.findViewById(R.id.imgMenuBulat);
            if (tvMenu != null) tvMenu.setText(nama);
            if (imgMenu != null) imgMenu.setImageResource(imageRes);
        }
    }

    private void setupProduk(int includeId, String nama, String harga, int imageRes) {
        View layout = findViewById(includeId);
        if (layout != null) {
            TextView tvNama = layout.findViewById(R.id.tvNamaProduk);
            TextView tvHarga = layout.findViewById(R.id.tvHargaProduk);
            ImageView img = layout.findViewById(R.id.imgItemProduk);
            if (tvNama != null) tvNama.setText(nama);
            if (tvHarga != null) tvHarga.setText(harga);
            if (img != null) img.setImageResource(imageRes);
        }
    }
}