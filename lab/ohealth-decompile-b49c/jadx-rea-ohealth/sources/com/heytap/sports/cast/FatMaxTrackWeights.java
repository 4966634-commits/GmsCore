package com.heytap.sports.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/a;", "", "", "out", "gap", TtmlNode.CENTER, "<init>", "(FFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "e", "()F", "b", "d", "c", "f", "sum", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FatMaxTrackWeights {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final FatMaxTrackWeights e = new FatMaxTrackWeights(18.0f, 1.0f, 60.0f);

    @NotNull
    public static final FatMaxTrackWeights f = new FatMaxTrackWeights(32.0f, 2.0f, 30.0f);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float out;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float gap;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float center;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\rR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0006\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/a$a;", "", "<init>", "()V", "Lcom/heytap/sports/cast/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "", "t", "d", "(Lcom/heytap/sports/cast/a;Lcom/heytap/sports/cast/a;F)Lcom/heytap/sports/cast/a;", "e", "displayT", "(F)Lcom/heytap/sports/cast/a;", "TYPE1_IN", "Lcom/heytap/sports/cast/a;", "()Lcom/heytap/sports/cast/a;", "TYPE1_OUT", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FatMaxTrackWeights a(float displayT) {
            return d(b(), c(), RangesKt.coerceIn(displayT, 0.0f, 1.0f));
        }

        @NotNull
        public final FatMaxTrackWeights b() {
            return FatMaxTrackWeights.e;
        }

        @NotNull
        public final FatMaxTrackWeights c() {
            return FatMaxTrackWeights.f;
        }

        @NotNull
        public final FatMaxTrackWeights d(@NotNull FatMaxTrackWeights a, @NotNull FatMaxTrackWeights b, float t) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return e(a, b, RangesKt.coerceIn(t, 0.0f, 1.0f));
        }

        @NotNull
        public final FatMaxTrackWeights e(@NotNull FatMaxTrackWeights a, @NotNull FatMaxTrackWeights b, float t) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return new FatMaxTrackWeights(a.getOut() + ((b.getOut() - a.getOut()) * t), a.getGap() + ((b.getGap() - a.getGap()) * t), a.getCenter() + ((b.getCenter() - a.getCenter()) * t));
        }

        public Companion() {
        }
    }

    public FatMaxTrackWeights(float f2, float f3, float f4) {
        this.out = f2;
        this.gap = f3;
        this.center = f4;
    }

    /* renamed from: c, reason: from getter */
    public final float getCenter() {
        return this.center;
    }

    /* renamed from: d, reason: from getter */
    public final float getGap() {
        return this.gap;
    }

    /* renamed from: e, reason: from getter */
    public final float getOut() {
        return this.out;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatMaxTrackWeights)) {
            return false;
        }
        FatMaxTrackWeights fatMaxTrackWeights = (FatMaxTrackWeights) other;
        return Float.compare(this.out, fatMaxTrackWeights.out) == 0 && Float.compare(this.gap, fatMaxTrackWeights.gap) == 0 && Float.compare(this.center, fatMaxTrackWeights.center) == 0;
    }

    public final float f() {
        return ((this.out + this.gap) * 2.0f) + this.center;
    }

    public int hashCode() {
        return (((Float.hashCode(this.out) * 31) + Float.hashCode(this.gap)) * 31) + Float.hashCode(this.center);
    }

    @NotNull
    public String toString() {
        return "FatMaxTrackWeights(out=" + this.out + ", gap=" + this.gap + ", center=" + this.center + ")";
    }
}
