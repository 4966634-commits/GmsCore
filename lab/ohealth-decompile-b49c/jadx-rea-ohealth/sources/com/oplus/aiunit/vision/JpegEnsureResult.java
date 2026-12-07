package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/dia;", "", "", "jpeg", "", "converted", "", "detail", "<init>", "([BZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[B", "c", "()[B", "b", "Z", "()Z", "Ljava/lang/String;", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.dia, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class JpegEnsureResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final byte[] jpeg;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean converted;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String detail;

    public JpegEnsureResult(@NotNull byte[] jpeg, boolean z, @NotNull String detail) {
        Intrinsics.checkNotNullParameter(jpeg, "jpeg");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.jpeg = jpeg;
        this.converted = z;
        this.detail = detail;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getConverted() {
        return this.converted;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final byte[] getJpeg() {
        return this.jpeg;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JpegEnsureResult)) {
            return false;
        }
        JpegEnsureResult jpegEnsureResult = (JpegEnsureResult) other;
        return Intrinsics.areEqual(this.jpeg, jpegEnsureResult.jpeg) && this.converted == jpegEnsureResult.converted && Intrinsics.areEqual(this.detail, jpegEnsureResult.detail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.jpeg) * 31;
        boolean z = this.converted;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((iHashCode + i) * 31) + this.detail.hashCode();
    }

    @NotNull
    public String toString() {
        return "JpegEnsureResult(jpeg=" + Arrays.toString(this.jpeg) + ", converted=" + this.converted + ", detail=" + this.detail + ")";
    }
}
