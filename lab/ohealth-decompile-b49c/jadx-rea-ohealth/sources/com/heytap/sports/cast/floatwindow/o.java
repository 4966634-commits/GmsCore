package com.heytap.sports.cast.floatwindow;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/o;", "", "<init>", "()V", "", "value", "min", "max", "d", "(III)I", "Lkotlin/Pair;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Lkotlin/Pair;", "delta", "screenH", "", "c", "(II)Z", "e", "(II)I", "lpY", "layoutScreenY", "maxWmTop", "cachedDelta", "saturationTolerancePx", "Lcom/heytap/sports/cast/floatwindow/o$a;", "b", "(IIILjava/lang/Integer;II)Lcom/heytap/sports/cast/floatwindow/o$a;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class o {

    @NotNull
    public static final o a = new o();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/o$a;", "", "", "maxLayoutY", "cachedDeltaToKeep", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.floatwindow.o$a, reason: from toString */
    public static final /* data */ class MaxLayoutYResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int maxLayoutY;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int cachedDeltaToKeep;

        public MaxLayoutYResult(int i, int i2) {
            this.maxLayoutY = i;
            this.cachedDeltaToKeep = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getCachedDeltaToKeep() {
            return this.cachedDeltaToKeep;
        }

        /* renamed from: b, reason: from getter */
        public final int getMaxLayoutY() {
            return this.maxLayoutY;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaxLayoutYResult)) {
                return false;
            }
            MaxLayoutYResult maxLayoutYResult = (MaxLayoutYResult) other;
            return this.maxLayoutY == maxLayoutYResult.maxLayoutY && this.cachedDeltaToKeep == maxLayoutYResult.cachedDeltaToKeep;
        }

        public int hashCode() {
            return (Integer.hashCode(this.maxLayoutY) * 31) + Integer.hashCode(this.cachedDeltaToKeep);
        }

        @NotNull
        public String toString() {
            return "MaxLayoutYResult(maxLayoutY=" + this.maxLayoutY + ", cachedDeltaToKeep=" + this.cachedDeltaToKeep + ")";
        }
    }

    @NotNull
    public final Pair<Integer, Integer> a(int min, int max) {
        Integer numValueOf;
        Integer numValueOf2;
        if (max < min) {
            numValueOf = Integer.valueOf(max);
            numValueOf2 = Integer.valueOf(min);
        } else {
            numValueOf = Integer.valueOf(min);
            numValueOf2 = Integer.valueOf(max);
        }
        return TuplesKt.to(numValueOf, numValueOf2);
    }

    @NotNull
    public final MaxLayoutYResult b(int lpY, int layoutScreenY, int maxWmTop, @Nullable Integer cachedDelta, int saturationTolerancePx, int screenH) {
        int iE = e(lpY - layoutScreenY, screenH);
        if (layoutScreenY < maxWmTop - saturationTolerancePx) {
            return new MaxLayoutYResult(maxWmTop + iE, iE);
        }
        if (cachedDelta != null) {
            iE = cachedDelta.intValue();
        }
        int iE2 = e(iE, screenH);
        return new MaxLayoutYResult(maxWmTop + iE2, iE2);
    }

    public final boolean c(int delta, int screenH) {
        if (screenH <= 0) {
            return true;
        }
        return Math.abs(delta) <= Math.max(screenH / 3, TypedValues.TransitionType.TYPE_DURATION);
    }

    public final int d(int value, int min, int max) {
        return max < min ? min : RangesKt.coerceIn(value, min, max);
    }

    public final int e(int delta, int screenH) {
        if (c(delta, screenH)) {
            return delta;
        }
        return 0;
    }
}
