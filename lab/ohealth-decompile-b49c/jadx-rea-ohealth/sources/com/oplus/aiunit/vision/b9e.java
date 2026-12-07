package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public final class b9e {

    @NotNull
    public static final b9e a = new b9e();

    @JvmStatic
    @Nullable
    public static final <T> T a(@Nullable String str, @NotNull Class<T> clazz) throws Exception {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (str == null || str.length() == 0) {
            u1b.b("ParserUtil", "jsonSource is empty or null");
            return null;
        }
        try {
            T t = (T) new Gson().fromJson(str, (Class) clazz);
            if (t != null) {
                u1b.a("ParserUtil", "json parsing successful, result: " + t);
                return t;
            }
            u1b.c("ParserUtil", "json parsing returned null for class: " + clazz.getSimpleName());
            return t;
        } catch (Exception e) {
            u1b.b("ParserUtil", "Failed to parse JSON for class " + clazz.getSimpleName() + ": " + e.getMessage());
            throw e;
        }
    }
}
