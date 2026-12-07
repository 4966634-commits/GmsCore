package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0007\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/z0f;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "type", "", "isOptimalRange", "<init>", "(IIIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "getWidth", "b", "getHeight", "c", "getType", "d", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.z0f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ProgressBackgroundKey {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isOptimalRange;

    public ProgressBackgroundKey(int i, int i2, int i3, boolean z) {
        this.width = i;
        this.height = i2;
        this.type = i3;
        this.isOptimalRange = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressBackgroundKey)) {
            return false;
        }
        ProgressBackgroundKey progressBackgroundKey = (ProgressBackgroundKey) other;
        return this.width == progressBackgroundKey.width && this.height == progressBackgroundKey.height && this.type == progressBackgroundKey.type && this.isOptimalRange == progressBackgroundKey.isOptimalRange;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.type)) * 31) + Boolean.hashCode(this.isOptimalRange);
    }

    @NotNull
    public String toString() {
        return "ProgressBackgroundKey(width=" + this.width + ", height=" + this.height + ", type=" + this.type + ", isOptimalRange=" + this.isOptimalRange + ")";
    }
}
