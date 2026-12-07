package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.facekit.converter.image.ImageFormat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/kxe;", "", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "cornerRadius", "format", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.kxe, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class PreviewResourceSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int cornerRadius;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int format;

    public PreviewResourceSpec(int i, int i2, int i3, int i4) {
        this.width = i;
        this.height = i2;
        this.cornerRadius = i3;
        this.format = i4;
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("preview 尺寸非法: " + i + "x" + i2);
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("preview 圆角半径非法: " + i3);
        }
        if (i4 == ImageFormat.PNG.getValue()) {
            return;
        }
        throw new IllegalArgumentException("preview 仅支持 PNG 输出格式: " + i4);
    }

    /* renamed from: a, reason: from getter */
    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    /* renamed from: b, reason: from getter */
    public final int getFormat() {
        return this.format;
    }

    /* renamed from: c, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* renamed from: d, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviewResourceSpec)) {
            return false;
        }
        PreviewResourceSpec previewResourceSpec = (PreviewResourceSpec) other;
        return this.width == previewResourceSpec.width && this.height == previewResourceSpec.height && this.cornerRadius == previewResourceSpec.cornerRadius && this.format == previewResourceSpec.format;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.cornerRadius)) * 31) + Integer.hashCode(this.format);
    }

    @NotNull
    public String toString() {
        return "PreviewResourceSpec(width=" + this.width + ", height=" + this.height + ", cornerRadius=" + this.cornerRadius + ", format=" + this.format + ")";
    }
}
