package com.heytap.health.watchface.business.creation.category.template.engine.parser;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/PictureLayoutCanvas;", "", "w", "", CmcdData.STREAMING_FORMAT_HLS, "<init>", "(II)V", "getW", "()I", "getH", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PictureLayoutCanvas {
    public static final int $stable = 0;

    @SerializedName(CmcdData.STREAMING_FORMAT_HLS)
    private final int h;

    @SerializedName("w")
    private final int w;

    /* JADX WARN: Illegal instructions before constructor call */
    public PictureLayoutCanvas() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ PictureLayoutCanvas copy$default(PictureLayoutCanvas pictureLayoutCanvas, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = pictureLayoutCanvas.w;
        }
        if ((i3 & 2) != 0) {
            i2 = pictureLayoutCanvas.h;
        }
        return pictureLayoutCanvas.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getW() {
        return this.w;
    }

    /* renamed from: component2, reason: from getter */
    public final int getH() {
        return this.h;
    }

    @NotNull
    public final PictureLayoutCanvas copy(int w, int h) {
        return new PictureLayoutCanvas(w, h);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PictureLayoutCanvas)) {
            return false;
        }
        PictureLayoutCanvas pictureLayoutCanvas = (PictureLayoutCanvas) other;
        return this.w == pictureLayoutCanvas.w && this.h == pictureLayoutCanvas.h;
    }

    public final int getH() {
        return this.h;
    }

    public final int getW() {
        return this.w;
    }

    public int hashCode() {
        return (Integer.hashCode(this.w) * 31) + Integer.hashCode(this.h);
    }

    @NotNull
    public String toString() {
        return "PictureLayoutCanvas(w=" + this.w + ", h=" + this.h + ")";
    }

    public PictureLayoutCanvas(int i, int i2) {
        this.w = i;
        this.h = i2;
    }

    public /* synthetic */ PictureLayoutCanvas(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
