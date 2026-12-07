package com.heytap.health.watchface.business.creation.category.template.trim;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/c;", "", "<init>", "()V", "", "durationMs", "maxTrimMs", "Lcom/heytap/health/watchface/business/creation/category/template/trim/c$b;", "b", "(JJ)Lcom/heytap/health/watchface/business/creation/category/template/trim/c$b;", "", "visibleWidthPx", "trimWindowMs", "", "c", "(IJ)D", "durationSec", "thumbWidthPx", "", "Lcom/heytap/health/watchface/business/creation/category/template/trim/c$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(DJII)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class c {

    @NotNull
    public static final c a = new c();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/c$a;", "", "", "timeMs", "", "widthPx", "<init>", "(JI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.c$a, reason: from toString */
    public static final /* data */ class FrameStripItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timeMs;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int widthPx;

        public FrameStripItem(long j, int i) {
            this.timeMs = j;
            this.widthPx = i;
        }

        /* renamed from: a, reason: from getter */
        public final long getTimeMs() {
            return this.timeMs;
        }

        /* renamed from: b, reason: from getter */
        public final int getWidthPx() {
            return this.widthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameStripItem)) {
                return false;
            }
            FrameStripItem frameStripItem = (FrameStripItem) other;
            return this.timeMs == frameStripItem.timeMs && this.widthPx == frameStripItem.widthPx;
        }

        public int hashCode() {
            return (Long.hashCode(this.timeMs) * 31) + Integer.hashCode(this.widthPx);
        }

        @NotNull
        public String toString() {
            return "FrameStripItem(timeMs=" + this.timeMs + ", widthPx=" + this.widthPx + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/c$b;", "", "", "trimInMs", "trimOutMs", "realTrimInMs", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "c", "getRealTrimInMs", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.trim.c$b, reason: from toString */
    public static final /* data */ class InitialTrim {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long trimInMs;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long trimOutMs;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long realTrimInMs;

        public InitialTrim(long j, long j2, long j3) {
            this.trimInMs = j;
            this.trimOutMs = j2;
            this.realTrimInMs = j3;
        }

        /* renamed from: a, reason: from getter */
        public final long getTrimInMs() {
            return this.trimInMs;
        }

        /* renamed from: b, reason: from getter */
        public final long getTrimOutMs() {
            return this.trimOutMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitialTrim)) {
                return false;
            }
            InitialTrim initialTrim = (InitialTrim) other;
            return this.trimInMs == initialTrim.trimInMs && this.trimOutMs == initialTrim.trimOutMs && this.realTrimInMs == initialTrim.realTrimInMs;
        }

        public int hashCode() {
            return (((Long.hashCode(this.trimInMs) * 31) + Long.hashCode(this.trimOutMs)) * 31) + Long.hashCode(this.realTrimInMs);
        }

        @NotNull
        public String toString() {
            return "InitialTrim(trimInMs=" + this.trimInMs + ", trimOutMs=" + this.trimOutMs + ", realTrimInMs=" + this.realTrimInMs + ")";
        }
    }

    @NotNull
    public final List<FrameStripItem> a(double durationSec, long maxTrimMs, int visibleWidthPx, int thumbWidthPx) {
        boolean z;
        if (durationSec <= AudioStats.AUDIO_AMPLITUDE_NONE || visibleWidthPx <= 0 || thumbWidthPx <= 0) {
            return CollectionsKt.emptyList();
        }
        double d = maxTrimMs / 1000.0d;
        double d2 = visibleWidthPx / thumbWidthPx;
        double d3 = d / d2;
        if (durationSec * 1000.0d < maxTrimMs + 100) {
            d3 = durationSec / d2;
            z = true;
        } else {
            d2 *= durationSec / d;
            z = false;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(d2), 1);
        if (z) {
            d3 = durationSec / iCoerceAtLeast;
        }
        ArrayList arrayList = new ArrayList();
        int i = iCoerceAtLeast - 1;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new FrameStripItem(MathKt.roundToLong(i2 * d3 * 1000.0d), thumbWidthPx));
        }
        arrayList.add(new FrameStripItem(MathKt.roundToLong(d3 * i * 1000.0d), z ? RangesKt.coerceAtLeast(visibleWidthPx - (thumbWidthPx * i), thumbWidthPx) : thumbWidthPx));
        return arrayList;
    }

    @NotNull
    public final InitialTrim b(long durationMs, long maxTrimMs) {
        return new InitialTrim(0L, Math.min(RangesKt.coerceAtLeast(durationMs, 0L), RangesKt.coerceAtLeast(maxTrimMs, 1L)), 0L);
    }

    public final double c(int visibleWidthPx, long trimWindowMs) {
        if (trimWindowMs <= 0 || visibleWidthPx <= 0) {
            return 1.0d;
        }
        return visibleWidthPx / trimWindowMs;
    }
}
