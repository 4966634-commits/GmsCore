package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* loaded from: classes12.dex */
public class v {
    public static String a(@NonNull String str) {
        String strA = ty6.a("z3KIovB0WYDvUF3dtfzvuAO10lj+P4J1EHk0LYTgX3LrC8EQ");
        return c(str, strA, (TextUtils.isEmpty(strA) || strA.length() <= 16) ? strA : strA.substring(0, 16), 2);
    }

    public static String b(@NonNull String str) {
        String strA = ty6.a("z3KIovB0WYDvUF3dtfzvuAO10lj+P4J1EHk0LYTgX3LrC8EQ");
        return c(str, strA, (TextUtils.isEmpty(strA) || strA.length() <= 16) ? strA : strA.substring(0, 16), 1);
    }

    @SuppressLint({"DeletedProvider", "GetInstance"})
    public static String c(String str, String str2, String str3, int i) {
        return w.b(str, str2, str3, i);
    }
}
