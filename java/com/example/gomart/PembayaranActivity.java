package com.example.gomart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class PembayaranActivity extends BaseActivity {

    private RadioGroup rgPembayaran;
    private Button btnBayar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pembayaran);

        rgPembayaran = findViewById(R.id.rgPembayaran);
        btnBayar = findViewById(R.id.btnBayar);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnBayar.setOnClickListener(v -> {
            int selectedId = rgPembayaran.getCheckedRadioButtonId();

            if (selectedId == R.id.rbCOD) {
                // Panggil dialog jika memilih COD sesuai permintaan Anda
                showSuccessDialog();
            } else if (selectedId == -1) {
                Toast.makeText(this, "Silakan pilih metode pembayaran!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Metode ini belum tersedia, pilih COD", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Pembayaran Berhasil");
        builder.setMessage("Terima kasih! Pesanan Anda dengan metode COD telah dikonfirmasi.");
        builder.setCancelable(false);
        builder.setPositiveButton("Kembali ke Beranda", (dialog, which) -> {
            Intent intent = new Intent(PembayaranActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
        builder.show();
    }
}