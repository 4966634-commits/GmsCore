package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes3.dex */
public class g6t {
    public static final g6t e = new g6t(true, 3, 1, null, null, -1);
    public final boolean a;
    public final String b;
    public final Throwable c;
    public final int d;

    public g6t(boolean z, int i, int i2, String str, Throwable th, long j) {
        this.a = z;
        this.d = i;
        this.b = str;
        this.c = th;
    }

    @Deprecated
    public static g6t b() {
        return e;
    }

    public static g6t c(@NonNull String str) {
        return new g6t(false, 1, 5, str, null, -1L);
    }

    public static g6t d(@NonNull String str, @NonNull Throwable th) {
        return new g6t(false, 1, 5, str, th, -1L);
    }

    @VisibleForTesting(otherwise = 3)
    public static g6t f(int i, long j) {
        return new g6t(true, i, 1, null, null, j);
    }

    public static g6t g(int i, int i2, @NonNull String str, Throwable th) {
        return new g6t(false, i, i2, str, th, -1L);
    }

    public String a() {
        return this.b;
    }

    public final void e() {
        if (this.a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th = this.c;
        if (th != null) {
            Log.d("GoogleCertificatesRslt", a(), th);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }

    public /* synthetic */ g6t(boolean z, int i, int i2, String str, Throwable th, long j, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
