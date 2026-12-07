package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.track.NearxTrackHelper;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import com.oplus.aiunit.vision.apn;
import com.oplus.nearx.track.TrackApi;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u0017\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/of5;", "Lcom/oplus/aiunit/vision/t6l;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;)V", "", "appId", "", "categoryId", "eventId", "", "map", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "b", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "d", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Z", "Z", "isV1Enable", "isV2Enable", "isV3Enable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasRemind", "e", "Lcom/oplus/aiunit/vision/n2b;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class of5 implements t6l {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isV1Enable;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean isV2Enable;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isV3Enable;

    /* renamed from: d, reason: from kotlin metadata */
    public AtomicBoolean hasRemind;

    /* renamed from: e, reason: from kotlin metadata */
    public final n2b logger;

    public of5(@NotNull Context context, @NotNull n2b logger) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(logger, "logger");
        this.logger = logger;
        this.isV1Enable = true;
        this.isV2Enable = true;
        this.isV3Enable = true;
        this.hasRemind = new AtomicBoolean(false);
    }

    @Override // com.oplus.aiunit.vision.t6l
    public void a(@NotNull Context context, int appId, @NotNull String categoryId, @NotNull String eventId, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(categoryId, "categoryId");
        Intrinsics.checkParameterIsNotNull(eventId, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "map");
        if (d(appId, categoryId, eventId, map) || c(categoryId, eventId, map) || b(context, appId, categoryId, eventId, map)) {
            return;
        }
        n2b.d(this.logger, "DefaultStatisticHandler", "统计上报库未接入->强烈建议引入统计上报，用以分析各项数据指标。", null, null, 12, null);
        if (this.hasRemind.compareAndSet(false, true)) {
            if (!this.isV3Enable) {
                n2b.d(this.logger, "DefaultStatisticHandler", "使用统计 V3.0 增加下方依赖即可：\n    implementation 'com.oplus.nearx:track:3.3.5'", null, null, 12, null);
            } else if (this.isV2Enable) {
                n2b.d(this.logger, "DefaultStatisticHandler", "使用统计 V1.0 增加下方依赖即可：\n    implementation('com.android.statistics.v2:statistics:5.4.13')", null, null, 12, null);
            } else {
                n2b.d(this.logger, "DefaultStatisticHandler", "使用统计 V2.0 增加下方依赖即可：\n    implementation 'com.heytap.nearx:track:1.0.8'\n    implementation 'androidx.annotation:annotation:1.1.0'", null, null, 12, null);
            }
        }
    }

    public final boolean b(Context context, int appId, String categoryId, String eventId, Map<String, String> map) {
        if (!this.isV1Enable) {
            return false;
        }
        try {
            NearMeStatistics.onBaseEvent(context, appId, new CustomEvent(categoryId, eventId, map));
        } catch (NoClassDefFoundError unused) {
            this.isV1Enable = false;
            return false;
        } catch (Throwable unused2) {
        }
        return true;
    }

    public final boolean c(String categoryId, String eventId, Map<String, String> map) {
        if (!this.isV2Enable) {
            return false;
        }
        try {
        } catch (NoClassDefFoundError unused) {
            this.isV2Enable = false;
            return false;
        } catch (Throwable unused2) {
        }
        if (!NearxTrackHelper.hasInit) {
            return false;
        }
        apn.a aVarB = apn.a.b(categoryId, eventId);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVarB.add(entry.getKey(), entry.getValue());
        }
        aVarB.a();
        return true;
    }

    public final boolean d(int appId, String categoryId, String eventId, Map<String, String> map) {
        if (!this.isV3Enable) {
            return false;
        }
        try {
            n2b n2bVar = this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append("统计SDK使用版本V3，统计上报数据为 ");
            TrackApi.Companion companion = TrackApi.INSTANCE;
            long j = appId;
            sb.append(companion.h(j));
            n2b.b(n2bVar, "Track", sb.toString(), null, null, 12, null);
            companion.h(j).J(categoryId, eventId, map);
            n2b.b(this.logger, "Track", "统计SDK使用版本V3，统计上报数据为 " + companion.h(j), null, null, 12, null);
        } catch (NoClassDefFoundError unused) {
            this.isV3Enable = false;
            return false;
        } catch (Throwable unused2) {
        }
        return true;
    }
}
