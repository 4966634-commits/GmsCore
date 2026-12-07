package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00106\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\"\u00108\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b\b\u00100\"\u0004\b7\u00102R\"\u0010:\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010.\u001a\u0004\b-\u00100\"\u0004\b9\u00102R\"\u0010<\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010.\u001a\u0004\b\u001e\u00100\"\u0004\b;\u00102R\"\u0010?\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\t\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b>\u0010\rR\"\u0010@\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b=\u0010\r¨\u0006A"}, d2 = {"Lcom/oplus/aiunit/vision/gj9;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "d", "()J", "n", "(J)V", "curDayMinTimestamp", "b", "getSleepStartTime", "v", "sleepStartTime", "c", "getSleepEndTime", "u", "sleepEndTime", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "Ljava/util/List;", "f", "()Ljava/util/List;", "lineDataList", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "e", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "getCurHrvDayStat", "()Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "o", "(Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;)V", "curHrvDayStat", "", "Z", "j", "()Z", "t", "(Z)V", "isNoData", "", "g", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "r", "(I)V", "maxValue", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAMING_FORMAT_SS, "minValue", "k", "avgValue", "q", "lowThreshold", TtmlNode.TAG_P, "highThreshold", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "chartStartTime", "chartEndTime", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.gj9, reason: from toString */
/* loaded from: classes10.dex */
public final class SleepHeartRateDayBean {

    /* renamed from: a, reason: from kotlin metadata */
    public long curDayMinTimestamp;

    /* renamed from: b, reason: from kotlin metadata */
    public long sleepStartTime;

    /* renamed from: c, reason: from kotlin metadata */
    public long sleepEndTime;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public PhysicalMentalStat curHrvDayStat;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public int maxValue;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public int minValue;

    /* renamed from: i, reason: from kotlin metadata */
    public int avgValue;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public int lowThreshold;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public int highThreshold;

    /* renamed from: l, reason: from kotlin metadata */
    public long chartStartTime;

    /* renamed from: m, reason: from kotlin metadata */
    public long chartEndTime;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<TimeStampedData> lineDataList = new ArrayList();

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean isNoData = true;

    /* renamed from: a, reason: from getter */
    public final int getAvgValue() {
        return this.avgValue;
    }

    /* renamed from: b, reason: from getter */
    public final long getChartEndTime() {
        return this.chartEndTime;
    }

    /* renamed from: c, reason: from getter */
    public final long getChartStartTime() {
        return this.chartStartTime;
    }

    /* renamed from: d, reason: from getter */
    public final long getCurDayMinTimestamp() {
        return this.curDayMinTimestamp;
    }

    /* renamed from: e, reason: from getter */
    public final int getHighThreshold() {
        return this.highThreshold;
    }

    @NotNull
    public final List<TimeStampedData> f() {
        return this.lineDataList;
    }

    /* renamed from: g, reason: from getter */
    public final int getLowThreshold() {
        return this.lowThreshold;
    }

    /* renamed from: h, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    /* renamed from: i, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsNoData() {
        return this.isNoData;
    }

    public final void k(int i) {
        this.avgValue = i;
    }

    public final void l(long j) {
        this.chartEndTime = j;
    }

    public final void m(long j) {
        this.chartStartTime = j;
    }

    public final void n(long j) {
        this.curDayMinTimestamp = j;
    }

    public final void o(@Nullable PhysicalMentalStat physicalMentalStat) {
        this.curHrvDayStat = physicalMentalStat;
    }

    public final void p(int i) {
        this.highThreshold = i;
    }

    public final void q(int i) {
        this.lowThreshold = i;
    }

    public final void r(int i) {
        this.maxValue = i;
    }

    public final void s(int i) {
        this.minValue = i;
    }

    public final void t(boolean z) {
        this.isNoData = z;
    }

    @NotNull
    public String toString() {
        wv8 wv8Var = wv8.a;
        return "SleepHeartRateDayBean(curDayMinTimestamp=" + wv8Var.x(this.curDayMinTimestamp, "yyy-MM-dd HH:mm") + ", isNoData=" + this.isNoData + ", maxValue=" + this.maxValue + ", minValue=" + this.minValue + ", lowThreshold=" + this.lowThreshold + ", highThreshold=" + this.highThreshold + ", chartStartTime=" + wv8Var.x(this.chartStartTime, "yyy-MM-dd HH:mm") + ",chartEndTime=" + wv8Var.x(this.chartEndTime, "yyy-MM-dd HH:mm") + Consistents.SPLIT_DOS;
    }

    public final void u(long j) {
        this.sleepEndTime = j;
    }

    public final void v(long j) {
        this.sleepStartTime = j;
    }
}
