package com.heytap.health.watchface.business.creation.category.template.editor.video.model;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/VideoCoverStrokeMeta;", "", "coverWidth", "", "coverHeight", "bboxLeft", "bboxTop", "bboxRight", "bboxBottom", "contourPoints", "", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/model/CoverContourPoint;", "<init>", "(IIIIIILjava/util/List;)V", "getCoverWidth", "()I", "getCoverHeight", "getBboxLeft", "getBboxTop", "getBboxRight", "getBboxBottom", "getContourPoints", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class VideoCoverStrokeMeta {
    public static final int $stable = 8;
    private final int bboxBottom;
    private final int bboxLeft;
    private final int bboxRight;
    private final int bboxTop;

    @NotNull
    private final List<CoverContourPoint> contourPoints;
    private final int coverHeight;
    private final int coverWidth;

    public VideoCoverStrokeMeta(int i, int i2, int i3, int i4, int i5, int i6, @NotNull List<CoverContourPoint> contourPoints) {
        Intrinsics.checkNotNullParameter(contourPoints, "contourPoints");
        this.coverWidth = i;
        this.coverHeight = i2;
        this.bboxLeft = i3;
        this.bboxTop = i4;
        this.bboxRight = i5;
        this.bboxBottom = i6;
        this.contourPoints = contourPoints;
    }

    public static /* synthetic */ VideoCoverStrokeMeta copy$default(VideoCoverStrokeMeta videoCoverStrokeMeta, int i, int i2, int i3, int i4, int i5, int i6, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = videoCoverStrokeMeta.coverWidth;
        }
        if ((i7 & 2) != 0) {
            i2 = videoCoverStrokeMeta.coverHeight;
        }
        if ((i7 & 4) != 0) {
            i3 = videoCoverStrokeMeta.bboxLeft;
        }
        if ((i7 & 8) != 0) {
            i4 = videoCoverStrokeMeta.bboxTop;
        }
        if ((i7 & 16) != 0) {
            i5 = videoCoverStrokeMeta.bboxRight;
        }
        if ((i7 & 32) != 0) {
            i6 = videoCoverStrokeMeta.bboxBottom;
        }
        if ((i7 & 64) != 0) {
            list = videoCoverStrokeMeta.contourPoints;
        }
        int i8 = i6;
        List list2 = list;
        int i9 = i5;
        int i10 = i3;
        return videoCoverStrokeMeta.copy(i, i2, i10, i4, i9, i8, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCoverWidth() {
        return this.coverWidth;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCoverHeight() {
        return this.coverHeight;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBboxLeft() {
        return this.bboxLeft;
    }

    /* renamed from: component4, reason: from getter */
    public final int getBboxTop() {
        return this.bboxTop;
    }

    /* renamed from: component5, reason: from getter */
    public final int getBboxRight() {
        return this.bboxRight;
    }

    /* renamed from: component6, reason: from getter */
    public final int getBboxBottom() {
        return this.bboxBottom;
    }

    @NotNull
    public final List<CoverContourPoint> component7() {
        return this.contourPoints;
    }

    @NotNull
    public final VideoCoverStrokeMeta copy(int coverWidth, int coverHeight, int bboxLeft, int bboxTop, int bboxRight, int bboxBottom, @NotNull List<CoverContourPoint> contourPoints) {
        Intrinsics.checkNotNullParameter(contourPoints, "contourPoints");
        return new VideoCoverStrokeMeta(coverWidth, coverHeight, bboxLeft, bboxTop, bboxRight, bboxBottom, contourPoints);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoCoverStrokeMeta)) {
            return false;
        }
        VideoCoverStrokeMeta videoCoverStrokeMeta = (VideoCoverStrokeMeta) other;
        return this.coverWidth == videoCoverStrokeMeta.coverWidth && this.coverHeight == videoCoverStrokeMeta.coverHeight && this.bboxLeft == videoCoverStrokeMeta.bboxLeft && this.bboxTop == videoCoverStrokeMeta.bboxTop && this.bboxRight == videoCoverStrokeMeta.bboxRight && this.bboxBottom == videoCoverStrokeMeta.bboxBottom && Intrinsics.areEqual(this.contourPoints, videoCoverStrokeMeta.contourPoints);
    }

    public final int getBboxBottom() {
        return this.bboxBottom;
    }

    public final int getBboxLeft() {
        return this.bboxLeft;
    }

    public final int getBboxRight() {
        return this.bboxRight;
    }

    public final int getBboxTop() {
        return this.bboxTop;
    }

    @NotNull
    public final List<CoverContourPoint> getContourPoints() {
        return this.contourPoints;
    }

    public final int getCoverHeight() {
        return this.coverHeight;
    }

    public final int getCoverWidth() {
        return this.coverWidth;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.coverWidth) * 31) + Integer.hashCode(this.coverHeight)) * 31) + Integer.hashCode(this.bboxLeft)) * 31) + Integer.hashCode(this.bboxTop)) * 31) + Integer.hashCode(this.bboxRight)) * 31) + Integer.hashCode(this.bboxBottom)) * 31) + this.contourPoints.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoCoverStrokeMeta(coverWidth=" + this.coverWidth + ", coverHeight=" + this.coverHeight + ", bboxLeft=" + this.bboxLeft + ", bboxTop=" + this.bboxTop + ", bboxRight=" + this.bboxRight + ", bboxBottom=" + this.bboxBottom + ", contourPoints=" + this.contourPoints + ")";
    }
}
