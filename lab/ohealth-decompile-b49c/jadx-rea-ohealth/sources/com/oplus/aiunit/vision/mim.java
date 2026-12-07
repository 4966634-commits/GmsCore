package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes8.dex */
public class mim {
    @NonNull
    public static String a(@NonNull String str) {
        try {
            return (String) xqg.l("android.os.SystemProperties").b("get", str).g();
        } catch (Exception unused) {
            f2b.g("SystemProperties", "get return defaultValue");
            return "";
        }
    }

    @NonNull
    public static String b(@NonNull String str, @Nullable String str2) {
        try {
            return (String) xqg.l("android.os.SystemProperties").b("get", str, str2).g();
        } catch (Exception unused) {
            f2b.g("SystemProperties", "get return def");
            return str2 == null ? "" : str2;
        }
    }
}
