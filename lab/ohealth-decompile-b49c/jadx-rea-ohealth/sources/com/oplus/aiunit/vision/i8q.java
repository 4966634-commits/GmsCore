package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes12.dex */
public final class i8q {
    @JvmStatic
    public static final SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("feedback_sp", 0);
    }

    @JvmStatic
    public static final boolean b(@Nullable Context context, @Nullable String str, boolean z) {
        SharedPreferences sharedPreferencesA = a(context);
        return sharedPreferencesA == null ? z : sharedPreferencesA.getBoolean(str, z);
    }
}
