package com.example.gomart;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class BaseActivity extends AppCompatActivity {
    protected FusedLocationProviderClient fusedLocationClient;
    protected final ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
    }

    // FUNGSI PENTING: Mengubah bahasa aplikasi secara paksa
    protected void setAppLocale(String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        Resources resources = getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());

        // Restart activity agar perubahan bahasa terlihat (opsional, tergantung kebutuhan)
        // recreate();
    }

    protected void detectLocation(LocationCallback callback) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            callback.onPermissionDenied();
            return;
        }

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                executorService.execute(() -> {
                    try {
                        Geocoder geocoder = new Geocoder(this, Locale.getDefault());
                        List<Address> addresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);
                        if (addresses != null && !addresses.isEmpty()) {
                            String countryCode = addresses.get(0).getCountryCode();
                            new Handler(Looper.getMainLooper()).post(() -> callback.onSuccess(countryCode));
                        } else {
                            new Handler(Looper.getMainLooper()).post(callback::onFailed);
                        }
                    } catch (Exception e) {
                        new Handler(Looper.getMainLooper()).post(callback::onFailed);
                    }
                });
            } else {
                callback.onFailed();
            }
        });
    }

    public interface LocationCallback {
        void onSuccess(String countryCode);
        void onFailed();
        void onPermissionDenied();
    }
}