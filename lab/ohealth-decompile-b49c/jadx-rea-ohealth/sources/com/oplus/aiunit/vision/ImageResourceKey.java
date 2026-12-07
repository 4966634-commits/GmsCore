package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0016\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/k3a;", "", "", "name", "", "imgFormat", "zoom", "tintColor", "<init>", "(Ljava/lang/String;III)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "c", "getZoom", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.k3a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ImageResourceKey {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int imgFormat;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int zoom;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int tintColor;

    public ImageResourceKey(@NotNull String name, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.imgFormat = i;
        this.zoom = i2;
        this.tintColor = i3;
    }

    /* renamed from: a, reason: from getter */
    public final int getImgFormat() {
        return this.imgFormat;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: c, reason: from getter */
    public final int getTintColor() {
        return this.tintColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageResourceKey)) {
            return false;
        }
        ImageResourceKey imageResourceKey = (ImageResourceKey) other;
        return Intrinsics.areEqual(this.name, imageResourceKey.name) && this.imgFormat == imageResourceKey.imgFormat && this.zoom == imageResourceKey.zoom && this.tintColor == imageResourceKey.tintColor;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + Integer.hashCode(this.imgFormat)) * 31) + Integer.hashCode(this.zoom)) * 31) + Integer.hashCode(this.tintColor);
    }

    @NotNull
    public String toString() {
        return "ImageResourceKey(name=" + this.name + ", imgFormat=" + this.imgFormat + ", zoom=" + this.zoom + ", tintColor=" + this.tintColor + ")";
    }
}
