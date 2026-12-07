package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/ygn;", "", "<init>", "()V", "c", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "d", "e", "Lcom/oplus/aiunit/vision/ygn$a;", "Lcom/oplus/aiunit/vision/ygn$b;", "Lcom/oplus/aiunit/vision/ygn$c;", "Lcom/oplus/aiunit/vision/ygn$d;", "Lcom/oplus/aiunit/vision/ygn$e;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class ygn {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/ygn$a;", "Lcom/oplus/aiunit/vision/ygn;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "scrollPx", "b", "viewportWidthPx", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ygn$a, reason: from toString */
    public static final /* data */ class FlingSettled extends ygn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int scrollPx;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int viewportWidthPx;

        /* renamed from: a, reason: from getter */
        public final int getScrollPx() {
            return this.scrollPx;
        }

        /* renamed from: b, reason: from getter */
        public final int getViewportWidthPx() {
            return this.viewportWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlingSettled)) {
                return false;
            }
            FlingSettled flingSettled = (FlingSettled) other;
            return this.scrollPx == flingSettled.scrollPx && this.viewportWidthPx == flingSettled.viewportWidthPx;
        }

        public int hashCode() {
            return (Integer.hashCode(this.scrollPx) * 31) + Integer.hashCode(this.viewportWidthPx);
        }

        @NotNull
        public String toString() {
            return "FlingSettled(scrollPx=" + this.scrollPx + ", viewportWidthPx=" + this.viewportWidthPx + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/ygn$b;", "Lcom/oplus/aiunit/vision/ygn;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "scrollPx", "b", "viewportWidthPx", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ygn$b, reason: from toString */
    public static final /* data */ class ScrubEnd extends ygn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int scrollPx;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int viewportWidthPx;

        /* renamed from: a, reason: from getter */
        public final int getScrollPx() {
            return this.scrollPx;
        }

        /* renamed from: b, reason: from getter */
        public final int getViewportWidthPx() {
            return this.viewportWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScrubEnd)) {
                return false;
            }
            ScrubEnd scrubEnd = (ScrubEnd) other;
            return this.scrollPx == scrubEnd.scrollPx && this.viewportWidthPx == scrubEnd.viewportWidthPx;
        }

        public int hashCode() {
            return (Integer.hashCode(this.scrollPx) * 31) + Integer.hashCode(this.viewportWidthPx);
        }

        @NotNull
        public String toString() {
            return "ScrubEnd(scrollPx=" + this.scrollPx + ", viewportWidthPx=" + this.viewportWidthPx + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/ygn$c;", "Lcom/oplus/aiunit/vision/ygn;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "scrollPx", "b", "viewportWidthPx", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ygn$c, reason: from toString */
    public static final /* data */ class ScrubMove extends ygn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int scrollPx;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int viewportWidthPx;

        /* renamed from: a, reason: from getter */
        public final int getScrollPx() {
            return this.scrollPx;
        }

        /* renamed from: b, reason: from getter */
        public final int getViewportWidthPx() {
            return this.viewportWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScrubMove)) {
                return false;
            }
            ScrubMove scrubMove = (ScrubMove) other;
            return this.scrollPx == scrubMove.scrollPx && this.viewportWidthPx == scrubMove.viewportWidthPx;
        }

        public int hashCode() {
            return (Integer.hashCode(this.scrollPx) * 31) + Integer.hashCode(this.viewportWidthPx);
        }

        @NotNull
        public String toString() {
            return "ScrubMove(scrollPx=" + this.scrollPx + ", viewportWidthPx=" + this.viewportWidthPx + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/ygn$d;", "Lcom/oplus/aiunit/vision/ygn;", "", "timeMs", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ygn$d, reason: from toString */
    public static final /* data */ class SetIndicator extends ygn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long timeMs;

        public SetIndicator(long j) {
            super(null);
            this.timeMs = j;
        }

        /* renamed from: a, reason: from getter */
        public final long getTimeMs() {
            return this.timeMs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetIndicator) && this.timeMs == ((SetIndicator) other).timeMs;
        }

        public int hashCode() {
            return Long.hashCode(this.timeMs);
        }

        @NotNull
        public String toString() {
            return "SetIndicator(timeMs=" + this.timeMs + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/ygn$e;", "Lcom/oplus/aiunit/vision/ygn;", "Lcom/oplus/aiunit/vision/bwn;", "trim", "<init>", "(Lcom/oplus/aiunit/vision/bwn;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/bwn;", "()Lcom/oplus/aiunit/vision/bwn;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ygn$e, reason: from toString */
    public static final /* data */ class SetTrim extends ygn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TrimRange trim;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetTrim(@NotNull TrimRange trim) {
            super(null);
            Intrinsics.checkNotNullParameter(trim, "trim");
            this.trim = trim;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TrimRange getTrim() {
            return this.trim;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SetTrim) && Intrinsics.areEqual(this.trim, ((SetTrim) other).trim);
        }

        public int hashCode() {
            return this.trim.hashCode();
        }

        @NotNull
        public String toString() {
            return "SetTrim(trim=" + this.trim + ")";
        }
    }

    public /* synthetic */ ygn(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ygn() {
    }
}
