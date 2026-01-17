package com.example.gomart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends BaseActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPass); // Pastikan ID sesuai di XML
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            // Dummy Validation: Email harus ada '@' dan password tidak kosong
            if (!email.isEmpty() && email.contains("@")) {
                if (!pass.isEmpty()) {
                    Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

                    // Lanjut ke MainActivity
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    etPassword.setError("Password harus diisi");
                }
            } else {
                etEmail.setError("Masukkan email dummy yang valid (contoh: user@mail.com)");
            }
        });
    }
}