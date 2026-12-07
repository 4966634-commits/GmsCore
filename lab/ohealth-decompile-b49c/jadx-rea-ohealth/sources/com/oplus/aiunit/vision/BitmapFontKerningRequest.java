package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/rm1;", "", "Lcom/oplus/aiunit/vision/tm1;", "context", "", "leadingCodePoint", "trailingCodePoint", "<init>", "(Lcom/oplus/aiunit/vision/tm1;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/tm1;", "()Lcom/oplus/aiunit/vision/tm1;", "b", "I", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.rm1, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class BitmapFontKerningRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BitmapFontRenderContext context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int leadingCodePoint;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int trailingCodePoint;

    public BitmapFontKerningRequest(@NotNull BitmapFontRenderContext context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.leadingCodePoint = i;
        this.trailingCodePoint = i2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BitmapFontRenderContext getContext() {
        return this.context;
    }

    /* renamed from: b, reason: from getter */
    public final int getLeadingCodePoint() {
        return this.leadingCodePoint;
    }

    /* renamed from: c, reason: from getter */
    public final int getTrailingCodePoint() {
        return this.trailingCodePoint;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapFontKerningRequest)) {
            return false;
        }
        BitmapFontKerningRequest bitmapFontKerningRequest = (BitmapFontKerningRequest) other;
        return Intrinsics.areEqual(this.context, bitmapFontKerningRequest.context) && this.leadingCodePoint == bitmapFontKerningRequest.leadingCodePoint && this.trailingCodePoint == bitmapFontKerningRequest.trailingCodePoint;
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + Integer.hashCode(this.leadingCodePoint)) * 31) + Integer.hashCode(this.trailingCodePoint);
    }

    @NotNull
    public String toString() {
        return "BitmapFontKerningRequest(context=" + this.context + ", leadingCodePoint=" + this.leadingCodePoint + ", trailingCodePoint=" + this.trailingCodePoint + ")";
    }
}
