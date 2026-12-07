package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

/* loaded from: classes8.dex */
public class kg0 extends ef1<AppCompatActivity> {
    public kg0(AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
    }

    @Override // com.oplus.aiunit.vision.qde
    public void a(int i, @NonNull String... strArr) {
        ActivityCompat.requestPermissions(b(), strArr, i);
    }
}
