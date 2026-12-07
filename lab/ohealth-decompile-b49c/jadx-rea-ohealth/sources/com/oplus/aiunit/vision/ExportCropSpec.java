package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/n97;", "", "", "visibleWidth", "visibleHeight", "panX", "panY", "<init>", "(FFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "d", "()F", "b", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.n97, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportCropSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float visibleWidth;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float visibleHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float panX;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float panY;

    public ExportCropSpec() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final float getPanX() {
        return this.panX;
    }

    /* renamed from: b, reason: from getter */
    public final float getPanY() {
        return this.panY;
    }

    /* renamed from: c, reason: from getter */
    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    /* renamed from: d, reason: from getter */
    public final float getVisibleWidth() {
        return this.visibleWidth;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportCropSpec)) {
            return false;
        }
        ExportCropSpec exportCropSpec = (ExportCropSpec) other;
        return Float.compare(this.visibleWidth, exportCropSpec.visibleWidth) == 0 && Float.compare(this.visibleHeight, exportCropSpec.visibleHeight) == 0 && Float.compare(this.panX, exportCropSpec.panX) == 0 && Float.compare(this.panY, exportCropSpec.panY) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.visibleWidth) * 31) + Float.hashCode(this.visibleHeight)) * 31) + Float.hashCode(this.panX)) * 31) + Float.hashCode(this.panY);
    }

    @NotNull
    public String toString() {
        return "ExportCropSpec(visibleWidth=" + this.visibleWidth + ", visibleHeight=" + this.visibleHeight + ", panX=" + this.panX + ", panY=" + this.panY + ")";
    }

    public ExportCropSpec(float f, float f2, float f3, float f4) {
        this.visibleWidth = f;
        this.visibleHeight = f2;
        this.panX = f3;
        this.panY = f4;
    }

    public /* synthetic */ ExportCropSpec(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
    }
}
