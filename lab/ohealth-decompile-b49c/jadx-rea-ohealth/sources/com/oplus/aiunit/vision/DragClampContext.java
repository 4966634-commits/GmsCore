package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0015\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/mk6;", "", "", "screenW", "screenH", "", "density", "scale", "offsetY", "windowHeightPx", "<init>", "(IIFFII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "e", "b", "d", "c", UserInfo.SEX_FEMALE, "()F", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mk6, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DragClampContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int screenW;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int screenH;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float density;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float scale;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int offsetY;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int windowHeightPx;

    public DragClampContext(int i, int i2, float f, float f2, int i3, int i4) {
        this.screenW = i;
        this.screenH = i2;
        this.density = f;
        this.scale = f2;
        this.offsetY = i3;
        this.windowHeightPx = i4;
    }

    /* renamed from: a, reason: from getter */
    public final float getDensity() {
        return this.density;
    }

    /* renamed from: b, reason: from getter */
    public final int getOffsetY() {
        return this.offsetY;
    }

    /* renamed from: c, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* renamed from: d, reason: from getter */
    public final int getScreenH() {
        return this.screenH;
    }

    /* renamed from: e, reason: from getter */
    public final int getScreenW() {
        return this.screenW;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DragClampContext)) {
            return false;
        }
        DragClampContext dragClampContext = (DragClampContext) other;
        return this.screenW == dragClampContext.screenW && this.screenH == dragClampContext.screenH && Float.compare(this.density, dragClampContext.density) == 0 && Float.compare(this.scale, dragClampContext.scale) == 0 && this.offsetY == dragClampContext.offsetY && this.windowHeightPx == dragClampContext.windowHeightPx;
    }

    /* renamed from: f, reason: from getter */
    public final int getWindowHeightPx() {
        return this.windowHeightPx;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.screenW) * 31) + Integer.hashCode(this.screenH)) * 31) + Float.hashCode(this.density)) * 31) + Float.hashCode(this.scale)) * 31) + Integer.hashCode(this.offsetY)) * 31) + Integer.hashCode(this.windowHeightPx);
    }

    @NotNull
    public String toString() {
        return "DragClampContext(screenW=" + this.screenW + ", screenH=" + this.screenH + ", density=" + this.density + ", scale=" + this.scale + ", offsetY=" + this.offsetY + ", windowHeightPx=" + this.windowHeightPx + ")";
    }
}
