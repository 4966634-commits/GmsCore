package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u0005\u0010\u001d\"\u0004\b\u0016\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/p02;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "f", "(F)V", "minValue", "b", "e", "maxValue", "", "J", "getSleepStartTime", "()J", CmcdData.STREAMING_FORMAT_HLS, "(J)V", "sleepStartTime", "d", "getSleepEndTime", "g", "sleepEndTime", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedCandleEntry;", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "dataList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class p02 {

    /* renamed from: a, reason: from kotlin metadata */
    public float minValue;

    /* renamed from: b, reason: from kotlin metadata */
    public float maxValue;

    /* renamed from: c, reason: from kotlin metadata */
    public long sleepStartTime;

    /* renamed from: d, reason: from kotlin metadata */
    public long sleepEndTime;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public List<TimeStampedCandleEntry> dataList;

    @Nullable
    public final List<TimeStampedCandleEntry> a() {
        return this.dataList;
    }

    /* renamed from: b, reason: from getter */
    public final float getMaxValue() {
        return this.maxValue;
    }

    /* renamed from: c, reason: from getter */
    public final float getMinValue() {
        return this.minValue;
    }

    public final void d(@Nullable List<TimeStampedCandleEntry> list) {
        this.dataList = list;
    }

    public final void e(float f) {
        this.maxValue = f;
    }

    public final void f(float f) {
        this.minValue = f;
    }

    public final void g(long j) {
        this.sleepEndTime = j;
    }

    public final void h(long j) {
        this.sleepStartTime = j;
    }
}
