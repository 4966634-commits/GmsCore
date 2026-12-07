package com.oplus.aiunit.vision;

import android.graphics.RectF;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/v9b;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/graphics/RectF;", "rect", "<init>", "(IILandroid/graphics/RectF;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.v9b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MaskOpaqueBounds {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final RectF rect;

    public MaskOpaqueBounds(int i, int i2, @NotNull RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.width = i;
        this.height = i2;
        this.rect = rect;
    }

    /* renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RectF getRect() {
        return this.rect;
    }

    /* renamed from: c, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaskOpaqueBounds)) {
            return false;
        }
        MaskOpaqueBounds maskOpaqueBounds = (MaskOpaqueBounds) other;
        return this.width == maskOpaqueBounds.width && this.height == maskOpaqueBounds.height && Intrinsics.areEqual(this.rect, maskOpaqueBounds.rect);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + this.rect.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaskOpaqueBounds(width=" + this.width + ", height=" + this.height + ", rect=" + this.rect + ")";
    }
}
