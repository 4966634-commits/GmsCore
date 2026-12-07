package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepDataStat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR$\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\nR$\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u001b\u0010\nR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010&\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b\u001e\u0010!\"\u0004\b%\u0010#R\"\u0010)\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b\f\u0010!\"\u0004\b(\u0010#R\"\u0010+\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0005\u0010!\"\u0004\b*\u0010#R(\u00102\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b'\u0010/\"\u0004\b0\u00101R(\u00104\u001a\b\u0012\u0004\u0012\u00020-0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010.\u001a\u0004\b\u0010\u0010/\"\u0004\b3\u00101¨\u00065"}, d2 = {"Lcom/oplus/aiunit/vision/qfj;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ofj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ofj;", "j", "()Lcom/oplus/aiunit/vision/ofj;", "v", "(Lcom/oplus/aiunit/vision/ofj;)V", "beforeSleepTimeData", "b", CmcdData.STREAM_TYPE_LIVE, "x", "beforeWorkingDaySleepTimeData", "c", "k", "w", "beforeWeekendDaySleepTimeData", "d", TtmlNode.TAG_P, "afterSleepTimeData", "e", "f", "r", "afterWorkingDaySleepTimeData", "q", "afterWeekendDaySleepTimeData", "", "g", "J", CmcdData.STREAMING_FORMAT_HLS, "()J", "t", "(J)V", "beforeChartLowestVisibleTime", CmcdData.STREAMING_FORMAT_SS, "beforeChartHighestVisibleTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "n", "afterChartLowestVisibleTime", CmcdData.OBJECT_TYPE_MANIFEST, "afterChartHighestVisibleTime", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "Ljava/util/List;", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "beforeList", "o", "afterList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class qfj {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ofj beforeSleepTimeData;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public ofj beforeWorkingDaySleepTimeData;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ofj beforeWeekendDaySleepTimeData;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public ofj afterSleepTimeData;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ofj afterWorkingDaySleepTimeData;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ofj afterWeekendDaySleepTimeData;

    /* renamed from: g, reason: from kotlin metadata */
    public long beforeChartLowestVisibleTime;

    /* renamed from: h, reason: from kotlin metadata */
    public long beforeChartHighestVisibleTime;

    /* renamed from: i, reason: from kotlin metadata */
    public long afterChartLowestVisibleTime;

    /* renamed from: j, reason: from kotlin metadata */
    public long afterChartHighestVisibleTime;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public List<SleepDataStat> beforeList = new ArrayList();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public List<SleepDataStat> afterList = new ArrayList();

    /* renamed from: a, reason: from getter */
    public final long getAfterChartHighestVisibleTime() {
        return this.afterChartHighestVisibleTime;
    }

    /* renamed from: b, reason: from getter */
    public final long getAfterChartLowestVisibleTime() {
        return this.afterChartLowestVisibleTime;
    }

    @NotNull
    public final List<SleepDataStat> c() {
        return this.afterList;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final ofj getAfterSleepTimeData() {
        return this.afterSleepTimeData;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final ofj getAfterWeekendDaySleepTimeData() {
        return this.afterWeekendDaySleepTimeData;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final ofj getAfterWorkingDaySleepTimeData() {
        return this.afterWorkingDaySleepTimeData;
    }

    /* renamed from: g, reason: from getter */
    public final long getBeforeChartHighestVisibleTime() {
        return this.beforeChartHighestVisibleTime;
    }

    /* renamed from: h, reason: from getter */
    public final long getBeforeChartLowestVisibleTime() {
        return this.beforeChartLowestVisibleTime;
    }

    @NotNull
    public final List<SleepDataStat> i() {
        return this.beforeList;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final ofj getBeforeSleepTimeData() {
        return this.beforeSleepTimeData;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final ofj getBeforeWeekendDaySleepTimeData() {
        return this.beforeWeekendDaySleepTimeData;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final ofj getBeforeWorkingDaySleepTimeData() {
        return this.beforeWorkingDaySleepTimeData;
    }

    public final void m(long j) {
        this.afterChartHighestVisibleTime = j;
    }

    public final void n(long j) {
        this.afterChartLowestVisibleTime = j;
    }

    public final void o(@NotNull List<SleepDataStat> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.afterList = list;
    }

    public final void p(@Nullable ofj ofjVar) {
        this.afterSleepTimeData = ofjVar;
    }

    public final void q(@Nullable ofj ofjVar) {
        this.afterWeekendDaySleepTimeData = ofjVar;
    }

    public final void r(@Nullable ofj ofjVar) {
        this.afterWorkingDaySleepTimeData = ofjVar;
    }

    public final void s(long j) {
        this.beforeChartHighestVisibleTime = j;
    }

    public final void t(long j) {
        this.beforeChartLowestVisibleTime = j;
    }

    public final void u(@NotNull List<SleepDataStat> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.beforeList = list;
    }

    public final void v(@Nullable ofj ofjVar) {
        this.beforeSleepTimeData = ofjVar;
    }

    public final void w(@Nullable ofj ofjVar) {
        this.beforeWeekendDaySleepTimeData = ofjVar;
    }

    public final void x(@Nullable ofj ofjVar) {
        this.beforeWorkingDaySleepTimeData = ofjVar;
    }
}
