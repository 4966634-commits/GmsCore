package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/um1;", "", "Lcom/oplus/aiunit/vision/tm1;", "context", "", "codePoint", "<init>", "(Lcom/oplus/aiunit/vision/tm1;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/tm1;", "b", "()Lcom/oplus/aiunit/vision/tm1;", "I", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.um1, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class BitmapGlyphRasterizeRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BitmapFontRenderContext context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int codePoint;

    public BitmapGlyphRasterizeRequest(@NotNull BitmapFontRenderContext context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.codePoint = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getCodePoint() {
        return this.codePoint;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final BitmapFontRenderContext getContext() {
        return this.context;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapGlyphRasterizeRequest)) {
            return false;
        }
        BitmapGlyphRasterizeRequest bitmapGlyphRasterizeRequest = (BitmapGlyphRasterizeRequest) other;
        return Intrinsics.areEqual(this.context, bitmapGlyphRasterizeRequest.context) && this.codePoint == bitmapGlyphRasterizeRequest.codePoint;
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + Integer.hashCode(this.codePoint);
    }

    @NotNull
    public String toString() {
        return "BitmapGlyphRasterizeRequest(context=" + this.context + ", codePoint=" + this.codePoint + ")";
    }
}
