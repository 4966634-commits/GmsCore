package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes8.dex */
public class ebe extends cfi {
    public String c;

    public ebe(AppCompatActivity appCompatActivity, String str) {
        super(appCompatActivity);
        this.c = str;
    }

    @Override // com.oplus.aiunit.vision.cfi
    public Uri b() {
        return d(this.c);
    }

    @Override // com.oplus.aiunit.vision.cfi
    public String c() {
        return "application/pdf";
    }
}
