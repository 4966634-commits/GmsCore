package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkotlinx/serialization/json/JsonObject;", "", "key", "Lkotlinx/serialization/json/JsonPrimitive;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", "", "default", "f", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;I)I", "", "d", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;F)F", CmcdData.STREAMING_FORMAT_HLS, "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Z)Z", "lib-face-kit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseJsonObjectValueSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseJsonObjectValueSupport.kt\ncom/heytap/facekit/converter/BaseJsonObjectValueSupportKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
/* loaded from: classes8.dex */
public final class eb1 {
    public static final JsonPrimitive a(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null || (jsonPrimitive instanceof JsonNull)) {
            return null;
        }
        return jsonPrimitive;
    }

    public static final boolean b(@NotNull JsonObject jsonObject, @NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonPrimitive jsonPrimitiveA = a(jsonObject, key);
        if (jsonPrimitiveA != null) {
            Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitiveA);
            if (booleanOrNull != null) {
                return booleanOrNull.booleanValue();
            }
            Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitiveA);
            if (intOrNull != null) {
                return intOrNull.intValue() != 0;
            }
        }
        return z;
    }

    public static /* synthetic */ boolean c(JsonObject jsonObject, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return b(jsonObject, str, z);
    }

    public static final float d(@NotNull JsonObject jsonObject, @NotNull String key, float f) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonPrimitive jsonPrimitiveA = a(jsonObject, key);
        if (jsonPrimitiveA != null) {
            Float floatOrNull = JsonElementKt.getFloatOrNull(jsonPrimitiveA);
            if (floatOrNull != null) {
                return floatOrNull.floatValue();
            }
            Float floatOrNull2 = StringsKt.toFloatOrNull(jsonPrimitiveA.getContent());
            if (floatOrNull2 != null) {
                return floatOrNull2.floatValue();
            }
        }
        return f;
    }

    public static /* synthetic */ float e(JsonObject jsonObject, String str, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return d(jsonObject, str, f);
    }

    public static final int f(@NotNull JsonObject jsonObject, @NotNull String key, int i) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonPrimitive jsonPrimitiveA = a(jsonObject, key);
        return (jsonPrimitiveA == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitiveA)) == null) ? i : intOrNull.intValue();
    }

    public static /* synthetic */ int g(JsonObject jsonObject, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return f(jsonObject, str, i);
    }

    @Nullable
    public static final String h(@NotNull JsonObject jsonObject, @NotNull String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonPrimitive jsonPrimitiveA = a(jsonObject, key);
        if (jsonPrimitiveA != null) {
            return jsonPrimitiveA.getContent();
        }
        return null;
    }

    @NotNull
    public static final String i(@NotNull JsonObject jsonObject, @NotNull String key, @NotNull String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        String strH = h(jsonObject, key);
        return strH == null ? str : strH;
    }
}
