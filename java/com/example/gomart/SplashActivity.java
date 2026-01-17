package com.example.gomart;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        final View rectLight = findViewById(R.id.rect_light);
        final View rectDark = findViewById(R.id.rect_dark);
        final LinearLayout logoLayout = findViewById(R.id.logoLayout);

        // Tunggu hingga view siap
        rectLight.post(() -> {
            float width = rectLight.getWidth();

            // POSISI AWAL: Letakkan rectLight di kiri tengah, rectDark di kanan tengah
            rectLight.setTranslationX(-width / 2f);
            rectDark.setTranslationX(width / 2f);

            // SET PIVOT: Agar berputar tepat di garis pertemuan (tengah layar)
            rectLight.setPivotX(width);
            rectLight.setPivotY(rectLight.getHeight() / 2f);

            rectDark.setPivotX(0);
            rectDark.setPivotY(rectDark.getHeight() / 2f);

            // 1. ANIMASI BERPUTAR 45 DERAJAT
            rectLight.animate().rotation(45).setDuration(1200)
                    .setInterpolator(new AccelerateDecelerateInterpolator());

            rectDark.animate().rotation(45).setDuration(1200)
                    .setInterpolator(new AccelerateDecelerateInterpolator())
                    .withEndAction(() -> {

                        // 2. ANIMASI MEMBUKA (Gunakan nilai sangat besar agar benar-benar keluar)
                        rectLight.animate().translationX(-width * 1.5f).setDuration(1000).start();
                        rectDark.animate().translationX(width * 1.5f).setDuration(1000).start();

                        // 3. FADE IN LOGO
                        logoLayout.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(800).start();
                    }).start();
        });

        // PINDAH KE HALAMAN BERIKUTNYA
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, StartActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, 4000);
    }
}