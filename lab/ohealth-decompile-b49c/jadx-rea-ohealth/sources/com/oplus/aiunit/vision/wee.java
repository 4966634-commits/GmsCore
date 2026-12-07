package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.cast.phone.PhoneFloatExpandStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJW\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/wee;", "", "<init>", "()V", "Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;", "strategy", "", "d", "(Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;)Z", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;)I", "", "fraction", "startDataTopDp", "endDataTopDp", "startLayoutY", "endLayoutY", "startHeightPx", "endHeightPx", "collapsing", "Lcom/oplus/aiunit/vision/wee$a;", "b", "(FLcom/heytap/sports/cast/phone/PhoneFloatExpandStrategy;FFIIIIZ)Lcom/oplus/aiunit/vision/wee$a;", TtmlNode.START, TtmlNode.END, "c", "(FFF)F", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class wee {

    @NotNull
    public static final wee a = new wee();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001f¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/wee$a;", "", "", "dataTopDp", "", "layoutY", "heightPx", "", "animatesLayoutY", "snapGeometry", "<init>", "(FIIZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "b", "I", "getLayoutY", "c", "getHeightPx", "d", "Z", "getAnimatesLayoutY", "()Z", "e", "getSnapGeometry", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.wee$a, reason: from toString */
    public static final /* data */ class Frame {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float dataTopDp;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layoutY;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int heightPx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean animatesLayoutY;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean snapGeometry;

        public Frame(float f, int i, int i2, boolean z, boolean z2) {
            this.dataTopDp = f;
            this.layoutY = i;
            this.heightPx = i2;
            this.animatesLayoutY = z;
            this.snapGeometry = z2;
        }

        /* renamed from: a, reason: from getter */
        public final float getDataTopDp() {
            return this.dataTopDp;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) other;
            return Float.compare(this.dataTopDp, frame.dataTopDp) == 0 && this.layoutY == frame.layoutY && this.heightPx == frame.heightPx && this.animatesLayoutY == frame.animatesLayoutY && this.snapGeometry == frame.snapGeometry;
        }

        public int hashCode() {
            return (((((((Float.hashCode(this.dataTopDp) * 31) + Integer.hashCode(this.layoutY)) * 31) + Integer.hashCode(this.heightPx)) * 31) + Boolean.hashCode(this.animatesLayoutY)) * 31) + Boolean.hashCode(this.snapGeometry);
        }

        @NotNull
        public String toString() {
            return "Frame(dataTopDp=" + this.dataTopDp + ", layoutY=" + this.layoutY + ", heightPx=" + this.heightPx + ", animatesLayoutY=" + this.animatesLayoutY + ", snapGeometry=" + this.snapGeometry + ")";
        }
    }

    public final int a(@NotNull PhoneFloatExpandStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (d(strategy)) {
            return 80;
        }
        return y6a.PRIORITY_HIGH_20;
    }

    @NotNull
    public final Frame b(float fraction, @NotNull PhoneFloatExpandStrategy strategy, float startDataTopDp, float endDataTopDp, int startLayoutY, int endLayoutY, int startHeightPx, int endHeightPx, boolean collapsing) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        float fCoerceIn = RangesKt.coerceIn(fraction, 0.0f, 1.0f);
        if (d(strategy)) {
            return new Frame(endDataTopDp, endLayoutY, endHeightPx, false, true);
        }
        float fC = c(startDataTopDp, endDataTopDp, fCoerceIn);
        if (!collapsing || fCoerceIn >= 1.0f) {
            startHeightPx = endHeightPx;
        }
        return new Frame(fC, startLayoutY, startHeightPx, false, false);
    }

    public final float c(float start, float end, float fraction) {
        return start + ((end - start) * RangesKt.coerceIn(fraction, 0.0f, 1.0f));
    }

    public final boolean d(@NotNull PhoneFloatExpandStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return strategy == PhoneFloatExpandStrategy.BOTTOM_LIFT;
    }
}
