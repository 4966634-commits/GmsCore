package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.cast.floatwindow.FloatWindowExpandStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b\"\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b-\u0010,R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b(\u0010,R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b0\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b.\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b1\u0010,R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b\u001e\u0010,¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/u87;", "", "Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;", "strategy", "", "reason", "", "startDataTopPx", "endDataTopPx", "", "startOffsetDp", "endOffsetDp", "startTranslationY", "endTranslationY", "startLayoutY", "endLayoutY", "safeTop", "maxWmTop", "topSpaceDp", "bottomRoomDp", "<init>", "(Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;Ljava/lang/String;IIFFFFIIIIFF)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;", "k", "()Lcom/heytap/sports/cast/floatwindow/FloatWindowExpandStrategy;", "b", "Ljava/lang/String;", "f", "c", "I", CmcdData.STREAMING_FORMAT_HLS, "d", "e", UserInfo.SEX_FEMALE, "getStartOffsetDp", "()F", "getEndOffsetDp", "g", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.u87, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ExpandMotionGeometry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FloatWindowExpandStrategy strategy;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String reason;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int startDataTopPx;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int endDataTopPx;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float startOffsetDp;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final float endOffsetDp;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float startTranslationY;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final float endTranslationY;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int startLayoutY;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int endLayoutY;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int safeTop;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int maxWmTop;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final float topSpaceDp;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final float bottomRoomDp;

    public ExpandMotionGeometry(@NotNull FloatWindowExpandStrategy strategy, @NotNull String reason, int i, int i2, float f, float f2, float f3, float f4, int i3, int i4, int i5, int i6, float f5, float f6) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.strategy = strategy;
        this.reason = reason;
        this.startDataTopPx = i;
        this.endDataTopPx = i2;
        this.startOffsetDp = f;
        this.endOffsetDp = f2;
        this.startTranslationY = f3;
        this.endTranslationY = f4;
        this.startLayoutY = i3;
        this.endLayoutY = i4;
        this.safeTop = i5;
        this.maxWmTop = i6;
        this.topSpaceDp = f5;
        this.bottomRoomDp = f6;
    }

    /* renamed from: a, reason: from getter */
    public final float getBottomRoomDp() {
        return this.bottomRoomDp;
    }

    /* renamed from: b, reason: from getter */
    public final int getEndDataTopPx() {
        return this.endDataTopPx;
    }

    /* renamed from: c, reason: from getter */
    public final int getEndLayoutY() {
        return this.endLayoutY;
    }

    /* renamed from: d, reason: from getter */
    public final float getEndTranslationY() {
        return this.endTranslationY;
    }

    /* renamed from: e, reason: from getter */
    public final int getMaxWmTop() {
        return this.maxWmTop;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpandMotionGeometry)) {
            return false;
        }
        ExpandMotionGeometry expandMotionGeometry = (ExpandMotionGeometry) other;
        return this.strategy == expandMotionGeometry.strategy && Intrinsics.areEqual(this.reason, expandMotionGeometry.reason) && this.startDataTopPx == expandMotionGeometry.startDataTopPx && this.endDataTopPx == expandMotionGeometry.endDataTopPx && Float.compare(this.startOffsetDp, expandMotionGeometry.startOffsetDp) == 0 && Float.compare(this.endOffsetDp, expandMotionGeometry.endOffsetDp) == 0 && Float.compare(this.startTranslationY, expandMotionGeometry.startTranslationY) == 0 && Float.compare(this.endTranslationY, expandMotionGeometry.endTranslationY) == 0 && this.startLayoutY == expandMotionGeometry.startLayoutY && this.endLayoutY == expandMotionGeometry.endLayoutY && this.safeTop == expandMotionGeometry.safeTop && this.maxWmTop == expandMotionGeometry.maxWmTop && Float.compare(this.topSpaceDp, expandMotionGeometry.topSpaceDp) == 0 && Float.compare(this.bottomRoomDp, expandMotionGeometry.bottomRoomDp) == 0;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* renamed from: g, reason: from getter */
    public final int getSafeTop() {
        return this.safeTop;
    }

    /* renamed from: h, reason: from getter */
    public final int getStartDataTopPx() {
        return this.startDataTopPx;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.strategy.hashCode() * 31) + this.reason.hashCode()) * 31) + Integer.hashCode(this.startDataTopPx)) * 31) + Integer.hashCode(this.endDataTopPx)) * 31) + Float.hashCode(this.startOffsetDp)) * 31) + Float.hashCode(this.endOffsetDp)) * 31) + Float.hashCode(this.startTranslationY)) * 31) + Float.hashCode(this.endTranslationY)) * 31) + Integer.hashCode(this.startLayoutY)) * 31) + Integer.hashCode(this.endLayoutY)) * 31) + Integer.hashCode(this.safeTop)) * 31) + Integer.hashCode(this.maxWmTop)) * 31) + Float.hashCode(this.topSpaceDp)) * 31) + Float.hashCode(this.bottomRoomDp);
    }

    /* renamed from: i, reason: from getter */
    public final int getStartLayoutY() {
        return this.startLayoutY;
    }

    /* renamed from: j, reason: from getter */
    public final float getStartTranslationY() {
        return this.startTranslationY;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final FloatWindowExpandStrategy getStrategy() {
        return this.strategy;
    }

    /* renamed from: l, reason: from getter */
    public final float getTopSpaceDp() {
        return this.topSpaceDp;
    }

    @NotNull
    public String toString() {
        return "ExpandMotionGeometry(strategy=" + this.strategy + ", reason=" + this.reason + ", startDataTopPx=" + this.startDataTopPx + ", endDataTopPx=" + this.endDataTopPx + ", startOffsetDp=" + this.startOffsetDp + ", endOffsetDp=" + this.endOffsetDp + ", startTranslationY=" + this.startTranslationY + ", endTranslationY=" + this.endTranslationY + ", startLayoutY=" + this.startLayoutY + ", endLayoutY=" + this.endLayoutY + ", safeTop=" + this.safeTop + ", maxWmTop=" + this.maxWmTop + ", topSpaceDp=" + this.topSpaceDp + ", bottomRoomDp=" + this.bottomRoomDp + ")";
    }
}
