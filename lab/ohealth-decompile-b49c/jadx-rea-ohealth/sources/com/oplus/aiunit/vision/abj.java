package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u001c\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u001b\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u0005\u0010\u0014\"\u0004\b\u001e\u0010\u0016R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b\u001d\u0010\"\"\u0004\b#\u0010$R(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\f\u0010\"\"\u0004\b&\u0010$R$\u0010.\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/abj;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "q", "(I)V", "beforeSleepAverageScore", "b", "d", CmcdData.OBJECT_TYPE_MANIFEST, "afterSleepAverageScore", "", "c", "J", "g", "()J", TtmlNode.TAG_P, "(J)V", "beforeChartLowestVisibleTime", "e", "n", "beforeChartHighestVisibleTime", CmcdData.STREAM_TYPE_LIVE, "afterChartLowestVisibleTime", "f", "j", "afterChartHighestVisibleTime", "", "Ljava/util/List;", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "beforeChartList", "k", "afterChartList", "Lcom/oplus/aiunit/vision/abj$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/abj$a;", "()Lcom/oplus/aiunit/vision/abj$a;", "r", "(Lcom/oplus/aiunit/vision/abj$a;)V", "maxScore", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class abj {

    /* renamed from: a, reason: from kotlin metadata */
    public int beforeSleepAverageScore;

    /* renamed from: b, reason: from kotlin metadata */
    public int afterSleepAverageScore;

    /* renamed from: c, reason: from kotlin metadata */
    public long beforeChartLowestVisibleTime;

    /* renamed from: d, reason: from kotlin metadata */
    public long beforeChartHighestVisibleTime;

    /* renamed from: e, reason: from kotlin metadata */
    public long afterChartLowestVisibleTime;

    /* renamed from: f, reason: from kotlin metadata */
    public long afterChartHighestVisibleTime;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<Integer> beforeChartList = new ArrayList();

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<Integer> afterChartList = new ArrayList();

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public a maxScore;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/abj$a;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "c", "(I)V", "sleepScore", "", "b", "J", "()J", "d", "(J)V", "timestamp", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public int sleepScore;

        /* renamed from: b, reason: from kotlin metadata */
        public long timestamp;

        /* renamed from: a, reason: from getter */
        public final int getSleepScore() {
            return this.sleepScore;
        }

        /* renamed from: b, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public final void c(int i) {
            this.sleepScore = i;
        }

        public final void d(long j) {
            this.timestamp = j;
        }
    }

    /* renamed from: a, reason: from getter */
    public final long getAfterChartHighestVisibleTime() {
        return this.afterChartHighestVisibleTime;
    }

    @NotNull
    public final List<Integer> b() {
        return this.afterChartList;
    }

    /* renamed from: c, reason: from getter */
    public final long getAfterChartLowestVisibleTime() {
        return this.afterChartLowestVisibleTime;
    }

    /* renamed from: d, reason: from getter */
    public final int getAfterSleepAverageScore() {
        return this.afterSleepAverageScore;
    }

    /* renamed from: e, reason: from getter */
    public final long getBeforeChartHighestVisibleTime() {
        return this.beforeChartHighestVisibleTime;
    }

    @NotNull
    public final List<Integer> f() {
        return this.beforeChartList;
    }

    /* renamed from: g, reason: from getter */
    public final long getBeforeChartLowestVisibleTime() {
        return this.beforeChartLowestVisibleTime;
    }

    /* renamed from: h, reason: from getter */
    public final int getBeforeSleepAverageScore() {
        return this.beforeSleepAverageScore;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final a getMaxScore() {
        return this.maxScore;
    }

    public final void j(long j) {
        this.afterChartHighestVisibleTime = j;
    }

    public final void k(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.afterChartList = list;
    }

    public final void l(long j) {
        this.afterChartLowestVisibleTime = j;
    }

    public final void m(int i) {
        this.afterSleepAverageScore = i;
    }

    public final void n(long j) {
        this.beforeChartHighestVisibleTime = j;
    }

    public final void o(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.beforeChartList = list;
    }

    public final void p(long j) {
        this.beforeChartLowestVisibleTime = j;
    }

    public final void q(int i) {
        this.beforeSleepAverageScore = i;
    }

    public final void r(@Nullable a aVar) {
        this.maxScore = aVar;
    }
}
