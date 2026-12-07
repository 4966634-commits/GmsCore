package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.healthbase.util.HealthFrgType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\n\u0010\bR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u001f\u0010#R\"\u0010&\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b\u0017\u0010#¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/ea9;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/da9;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "dayWarnList", "b", "c", "monthWarnList", "Lcom/oplus/aiunit/vision/fa9;", "mergeLabelList", "", "d", "I", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "warningCount", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "e", "Lcom/heytap/health/healthbase/util/HealthFrgType;", "getType", "()Lcom/heytap/health/healthbase/util/HealthFrgType;", "g", "(Lcom/heytap/health/healthbase/util/HealthFrgType;)V", "type", "", "f", "J", "getStartTime", "()J", "(J)V", "startTime", "getEndTime", "endTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ea9 {

    /* renamed from: d, reason: from kotlin metadata */
    public int warningCount;

    /* renamed from: f, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: g, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<HeartRateWarnDayBean> dayWarnList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<HeartRateWarnDayBean> monthWarnList = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<HeartRateWarnLabelBean> mergeLabelList = new ArrayList();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public HealthFrgType type = HealthFrgType.DAY;

    @NotNull
    public final List<HeartRateWarnDayBean> a() {
        return this.dayWarnList;
    }

    @NotNull
    public final List<HeartRateWarnLabelBean> b() {
        return this.mergeLabelList;
    }

    @NotNull
    public final List<HeartRateWarnDayBean> c() {
        return this.monthWarnList;
    }

    /* renamed from: d, reason: from getter */
    public final int getWarningCount() {
        return this.warningCount;
    }

    public final void e(long j) {
        this.endTime = j;
    }

    public final void f(long j) {
        this.startTime = j;
    }

    public final void g(@NotNull HealthFrgType healthFrgType) {
        Intrinsics.checkNotNullParameter(healthFrgType, "<set-?>");
        this.type = healthFrgType;
    }

    public final void h(int i) {
        this.warningCount = i;
    }
}
