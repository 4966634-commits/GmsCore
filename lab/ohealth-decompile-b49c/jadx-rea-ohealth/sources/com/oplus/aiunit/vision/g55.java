package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002(\u0012\u0004\u0012\u00020\u0002\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J;\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022 \u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR:\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\u0002\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/g55;", "", "", "", "Lcom/oplus/aiunit/vision/i45;", "<init>", "()V", "dateKey", "value", "", "b", "(Ljava/lang/String;Ljava/util/Map;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/util/Map;", "", "Ljava/util/Map;", "cache", "usagecalculate_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class g55 {

    @NotNull
    public static final g55 a = new g55();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Map<String, Map<String, i45>>> cache;

    static {
        Map<String, Map<String, Map<String, i45>>> mapSynchronizedMap = Collections.synchronizedMap(new ArrayMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(\n        ArrayMap()\n    )");
        cache = mapSynchronizedMap;
    }

    @Nullable
    public Map<String, Map<String, i45>> a(@Nullable String dateKey) {
        Map<String, Map<String, Map<String, i45>>> map = cache;
        if (map.containsKey(dateKey)) {
            return map.get(dateKey);
        }
        return null;
    }

    public void b(@Nullable String dateKey, @Nullable Map<String, ? extends Map<String, i45>> value) {
        if (dateKey == null) {
            return;
        }
        cache.put(dateKey, value);
    }
}
