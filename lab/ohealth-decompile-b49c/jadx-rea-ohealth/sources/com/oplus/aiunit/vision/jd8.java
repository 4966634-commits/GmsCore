package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.kd8;

/* loaded from: classes9.dex */
public final class jd8 implements kd8.a {
    public final cn1 a;

    @Nullable
    public final en0 b;

    public jd8(cn1 cn1Var, @Nullable en0 en0Var) {
        this.a = cn1Var;
        this.b = en0Var;
    }

    @Override // com.oplus.aiunit.vision.kd8.a
    @NonNull
    public byte[] a(int i) {
        en0 en0Var = this.b;
        return en0Var == null ? new byte[i] : (byte[]) en0Var.c(i, byte[].class);
    }

    @Override // com.oplus.aiunit.vision.kd8.a
    @NonNull
    public Bitmap b(int i, int i2, @NonNull Bitmap.Config config) {
        return this.a.e(i, i2, config);
    }

    @Override // com.oplus.aiunit.vision.kd8.a
    public void c(@NonNull Bitmap bitmap) {
        this.a.c(bitmap);
    }

    @Override // com.oplus.aiunit.vision.kd8.a
    @NonNull
    public int[] d(int i) {
        en0 en0Var = this.b;
        return en0Var == null ? new int[i] : (int[]) en0Var.c(i, int[].class);
    }

    @Override // com.oplus.aiunit.vision.kd8.a
    public void e(@NonNull byte[] bArr) {
        en0 en0Var = this.b;
        if (en0Var == null) {
            return;
        }
        en0Var.e(bArr);
    }

    @Override // com.oplus.aiunit.vision.kd8.a
    public void f(@NonNull int[] iArr) {
        en0 en0Var = this.b;
        if (en0Var == null) {
            return;
        }
        en0Var.e(iArr);
    }
}
