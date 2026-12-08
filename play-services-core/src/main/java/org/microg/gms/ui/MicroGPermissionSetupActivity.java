package org.microg.gms.ui;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

/**
 * One-shot setup when opening microG Settings: request runtime permissions and battery whitelist.
 * Dangerous permissions still require user taps; {@code adb pm grant} covers headless/LAN setup.
 */
public class MicroGPermissionSetupActivity extends AppCompatActivity {
    public static final String PREFS = "org.microg.gms.permission_setup";
    private static final String KEY_DONE = "setup_complete_v1";

    private static final int REQ_PERMS = 9001;
    private static final int REQ_BATTERY = 9002;
    private static final int REQ_OVERLAY = 9003;

    private int permBatchIndex;
    private List<String[]> permBatches;

    public static boolean needsSetup(android.content.Context context) {
        SharedPreferences p = context.getSharedPreferences(PREFS, MODE_PRIVATE);
        if (p.getBoolean(KEY_DONE, false)) {
            return false;
        }
        return !allRuntimeGranted(context) || !batteryIgnored(context);
    }

    public static void markComplete(android.content.Context context) {
        context.getSharedPreferences(PREFS, MODE_PRIVATE).edit().putBoolean(KEY_DONE, true).apply();
    }

    private static boolean batteryIgnored(android.content.Context context) {
        PowerManager pm = (PowerManager) context.getSystemService(POWER_SERVICE);
        return pm != null && pm.isIgnoringBatteryOptimizations(context.getPackageName());
    }

    private static boolean allRuntimeGranted(android.content.Context context) {
        for (String perm : runtimePermissions()) {
            if (ContextCompat.checkSelfPermission(context, perm) != PackageManager.PERMISSION_GRANTED) {
                return false;
            }
        }
        return true;
    }

    static List<String> runtimePermissions() {
        List<String> perms = new ArrayList<>();
        perms.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        perms.add(Manifest.permission.ACCESS_FINE_LOCATION);
        if (Build.VERSION.SDK_INT >= 29) {
            perms.add(Manifest.permission.ACCESS_BACKGROUND_LOCATION);
        }
        perms.add(Manifest.permission.READ_PHONE_STATE);
        perms.add(Manifest.permission.GET_ACCOUNTS);
        if (Build.VERSION.SDK_INT >= 33) {
            perms.add(Manifest.permission.POST_NOTIFICATIONS);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            perms.add(Manifest.permission.BLUETOOTH_CONNECT);
            perms.add(Manifest.permission.BLUETOOTH_SCAN);
        }
        if (Build.VERSION.SDK_INT < 33) {
            perms.add(Manifest.permission.READ_EXTERNAL_STORAGE);
            perms.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }
        if (Build.VERSION.SDK_INT <= 32) {
            perms.add(Manifest.permission.RECEIVE_SMS);
        }
        perms.add(Manifest.permission.CAMERA);
        return perms;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        permBatches = buildBatches();
        permBatchIndex = 0;
        requestNextBatchOrBattery();
    }

    private List<String[]> buildBatches() {
        List<String> missing = new ArrayList<>();
        for (String perm : runtimePermissions()) {
            if (ContextCompat.checkSelfPermission(this, perm) != PackageManager.PERMISSION_GRANTED) {
                missing.add(perm);
            }
        }
        List<String[]> batches = new ArrayList<>();
        if (!missing.isEmpty()) {
            // Background location must be requested after fine/coarse on API 29+.
            List<String> standard = new ArrayList<>();
            String bg = Manifest.permission.ACCESS_BACKGROUND_LOCATION;
            for (String p : missing) {
                if (!bg.equals(p)) {
                    standard.add(p);
                }
            }
            if (!standard.isEmpty()) {
                batches.add(standard.toArray(new String[0]));
            }
            if (missing.contains(bg)) {
                batches.add(new String[]{bg});
            }
        }
        return batches;
    }

    private void requestNextBatchOrBattery() {
        while (permBatchIndex < permBatches.size()) {
            String[] batch = permBatches.get(permBatchIndex++);
            requestPermissions(batch, REQ_PERMS);
            return;
        }
        if (!batteryIgnored(this)) {
            Intent intent = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, REQ_BATTERY);
            return;
        }
        if (!Settings.canDrawOverlays(this)) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, REQ_OVERLAY);
            return;
        }
        finishOk();
    }

    private void finishOk() {
        markComplete(this);
        setResult(RESULT_OK);
        finish();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
            @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_PERMS) {
            requestNextBatchOrBattery();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_BATTERY || requestCode == REQ_OVERLAY) {
            requestNextBatchOrBattery();
        }
    }
}