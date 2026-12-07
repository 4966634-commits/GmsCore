package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u0004\u0018\u00010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/db1;", "", "<init>", "()V", "Lkotlinx/serialization/json/JsonObject;", "", "key", "", "default", "g", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "", "e", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;F)F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "j", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "c", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Z)Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class db1 {
    public static /* synthetic */ boolean d(db1 db1Var, JsonObject jsonObject, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: boolValue");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return db1Var.c(jsonObject, str, z);
    }

    public static /* synthetic */ float f(db1 db1Var, JsonObject jsonObject, String str, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: floatValue");
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return db1Var.e(jsonObject, str, f);
    }

    public static /* synthetic */ int h(db1 db1Var, JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: intValue");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return db1Var.g(jsonObject, str, i);
    }

    public final boolean c(@NotNull JsonObject jsonObject, @NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return eb1.b(jsonObject, key, z);
    }

    public final float e(@NotNull JsonObject jsonObject, @NotNull String key, float f) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return eb1.d(jsonObject, key, f);
    }

    public final int g(@NotNull JsonObject jsonObject, @NotNull String key, int i) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return eb1.f(jsonObject, key, i);
    }

    @Nullable
    public final String i(@NotNull JsonObject jsonObject, @NotNull String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return eb1.h(jsonObject, key);
    }

    @NotNull
    public final String j(@NotNull JsonObject jsonObject, @NotNull String key, @NotNull String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        return eb1.i(jsonObject, key, str);
    }
}
