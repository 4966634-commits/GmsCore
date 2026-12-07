package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes7.dex */
public final class a9e {

    @NotNull
    public static final a9e a = new a9e();

    @JvmStatic
    @Nullable
    public static final <T> T a(@Nullable String str, @NotNull Class<T> clazz) throws Exception {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (str == null || str.length() == 0) {
            v1b.b("ParserUtil", "jsonSource is empty or null");
            return null;
        }
        try {
            T t = (T) new Gson().fromJson(str, (Class) clazz);
            if (t != null) {
                v1b.a("ParserUtil", "json parsing successful, result: " + t);
                return t;
            }
            v1b.d("ParserUtil", "json parsing returned null for class: " + clazz.getSimpleName());
            return t;
        } catch (Exception e) {
            v1b.b("ParserUtil", "Failed to parse JSON for class " + clazz.getSimpleName() + ": " + e.getMessage());
            throw e;
        }
    }
}
