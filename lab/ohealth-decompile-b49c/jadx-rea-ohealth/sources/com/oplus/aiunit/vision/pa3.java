package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes7.dex */
public class pa3 {
    public static long a(Context context) {
        return context.getSharedPreferences("global_data", 0).getLong("update_time", 0L);
    }

    public static void b(Context context, long j) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("global_data", 0).edit();
        editorEdit.putLong("update_time", j);
        editorEdit.apply();
    }
}
