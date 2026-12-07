package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/wy0;", "", "", "leftPx", "topPx", "widthPx", "heightPx", "<init>", "(FFFF)V", "x", "y", "Lkotlin/Pair;", "e", "(FF)Lkotlin/Pair;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "b", "()F", "c", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wy0, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class BRingLayout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float leftPx;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float topPx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float widthPx;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float heightPx;

    public BRingLayout(float f, float f2, float f3, float f4) {
        this.leftPx = f;
        this.topPx = f2;
        this.widthPx = f3;
        this.heightPx = f4;
    }

    /* renamed from: a, reason: from getter */
    public final float getHeightPx() {
        return this.heightPx;
    }

    /* renamed from: b, reason: from getter */
    public final float getLeftPx() {
        return this.leftPx;
    }

    /* renamed from: c, reason: from getter */
    public final float getTopPx() {
        return this.topPx;
    }

    /* renamed from: d, reason: from getter */
    public final float getWidthPx() {
        return this.widthPx;
    }

    @Nullable
    public final Pair<Float, Float> e(float x, float y) {
        float f = this.widthPx;
        if (f > 0.0f) {
            float f2 = this.heightPx;
            if (f2 > 0.0f) {
                float f3 = (x - this.leftPx) / f;
                float f4 = (y - this.topPx) / f2;
                if (0.0f <= f3 && f3 <= 1.0f && 0.0f <= f4 && f4 <= 1.0f) {
                    return TuplesKt.to(Float.valueOf(f3), Float.valueOf(f4));
                }
            }
        }
        return null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BRingLayout)) {
            return false;
        }
        BRingLayout bRingLayout = (BRingLayout) other;
        return Float.compare(this.leftPx, bRingLayout.leftPx) == 0 && Float.compare(this.topPx, bRingLayout.topPx) == 0 && Float.compare(this.widthPx, bRingLayout.widthPx) == 0 && Float.compare(this.heightPx, bRingLayout.heightPx) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.leftPx) * 31) + Float.hashCode(this.topPx)) * 31) + Float.hashCode(this.widthPx)) * 31) + Float.hashCode(this.heightPx);
    }

    @NotNull
    public String toString() {
        return "BRingLayout(leftPx=" + this.leftPx + ", topPx=" + this.topPx + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ")";
    }
}
