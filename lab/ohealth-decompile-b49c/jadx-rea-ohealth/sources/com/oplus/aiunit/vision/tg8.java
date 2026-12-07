package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public final class tg8 {
    public final String a;

    @Nullable
    public final String b;

    public tg8(@NonNull String str) {
        this(str, null);
    }

    public boolean a(int i) {
        return Log.isLoggable(this.a, i);
    }

    public void b(@NonNull String str, @NonNull String str2) {
        if (a(3)) {
            Log.d(str, g(str2));
        }
    }

    public void c(@NonNull String str, @NonNull String str2) {
        if (a(6)) {
            Log.e(str, g(str2));
        }
    }

    public void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
        if (a(6)) {
            Log.e(str, g(str2), th);
        }
    }

    public void e(@NonNull String str, @NonNull String str2) {
        if (a(2)) {
            Log.v(str, g(str2));
        }
    }

    public void f(@NonNull String str, @NonNull String str2) {
        if (a(5)) {
            Log.w(str, g(str2));
        }
    }

    public final String g(String str) {
        String str2 = this.b;
        return str2 == null ? str : str2.concat(str);
    }

    public tg8(@NonNull String str, @Nullable String str2) {
        ise.m(str, "log tag cannot be null");
        ise.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
