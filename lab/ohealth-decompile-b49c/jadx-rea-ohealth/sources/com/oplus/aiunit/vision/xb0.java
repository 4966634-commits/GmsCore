package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* loaded from: classes9.dex */
public class xb0 {
    public final Vibrator a;
    public AudioAttributes b;
    public VibrationAttributes c;
    public boolean d;
    public boolean e;

    public xb0(Context context) {
        this.d = false;
        this.e = false;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            this.a = sb0.a(context.getSystemService("vibrator_manager")).getDefaultVibrator();
        } else {
            this.a = (Vibrator) context.getSystemService("vibrator");
        }
        Vibrator vibrator = this.a;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        this.d = true;
        if (this.a.hasAmplitudeControl()) {
            this.e = true;
        }
        if (i >= 33) {
            this.c = wb0.a().setUsage(19).build();
        } else {
            this.b = new AudioAttributes.Builder().setContentType(4).setUsage(14).build();
        }
    }

    @SuppressLint({"MissingPermission"})
    public void a(int i) {
        if (this.d) {
            this.a.vibrate(VibrationEffect.createOneShot(i, -1));
        }
    }

    @SuppressLint({"MissingPermission"})
    public void b(int i, int i2, boolean z) {
        if (this.e) {
            this.a.vibrate(VibrationEffect.createOneShot(i, mib.d(i2, 0, 255)));
        } else if (z) {
            a(i);
        }
    }
}
