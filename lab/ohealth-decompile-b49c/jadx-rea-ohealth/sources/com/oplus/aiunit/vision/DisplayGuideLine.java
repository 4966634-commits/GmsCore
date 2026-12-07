package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/kb6;", "", "", "startX", "startY", "endX", "endY", "<init>", "(FFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "b", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.kb6, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DisplayGuideLine {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float startX;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float startY;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float endX;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float endY;

    public DisplayGuideLine(float f, float f2, float f3, float f4) {
        this.startX = f;
        this.startY = f2;
        this.endX = f3;
        this.endY = f4;
    }

    /* renamed from: a, reason: from getter */
    public final float getEndX() {
        return this.endX;
    }

    /* renamed from: b, reason: from getter */
    public final float getEndY() {
        return this.endY;
    }

    /* renamed from: c, reason: from getter */
    public final float getStartX() {
        return this.startX;
    }

    /* renamed from: d, reason: from getter */
    public final float getStartY() {
        return this.startY;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayGuideLine)) {
            return false;
        }
        DisplayGuideLine displayGuideLine = (DisplayGuideLine) other;
        return Float.compare(this.startX, displayGuideLine.startX) == 0 && Float.compare(this.startY, displayGuideLine.startY) == 0 && Float.compare(this.endX, displayGuideLine.endX) == 0 && Float.compare(this.endY, displayGuideLine.endY) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.startX) * 31) + Float.hashCode(this.startY)) * 31) + Float.hashCode(this.endX)) * 31) + Float.hashCode(this.endY);
    }

    @NotNull
    public String toString() {
        return "DisplayGuideLine(startX=" + this.startX + ", startY=" + this.startY + ", endX=" + this.endX + ", endY=" + this.endY + ")";
    }
}
