package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/tm1;", "", "", "fontPath", "", TtmlNode.ATTR_TTS_FONT_SIZE, "bitsPerPixel", "<init>", "(Ljava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.tm1, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class BitmapFontRenderContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fontPath;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int fontSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int bitsPerPixel;

    public BitmapFontRenderContext(@NotNull String fontPath, int i, int i2) {
        Intrinsics.checkNotNullParameter(fontPath, "fontPath");
        this.fontPath = fontPath;
        this.fontSize = i;
        this.bitsPerPixel = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getBitsPerPixel() {
        return this.bitsPerPixel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFontPath() {
        return this.fontPath;
    }

    /* renamed from: c, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapFontRenderContext)) {
            return false;
        }
        BitmapFontRenderContext bitmapFontRenderContext = (BitmapFontRenderContext) other;
        return Intrinsics.areEqual(this.fontPath, bitmapFontRenderContext.fontPath) && this.fontSize == bitmapFontRenderContext.fontSize && this.bitsPerPixel == bitmapFontRenderContext.bitsPerPixel;
    }

    public int hashCode() {
        return (((this.fontPath.hashCode() * 31) + Integer.hashCode(this.fontSize)) * 31) + Integer.hashCode(this.bitsPerPixel);
    }

    @NotNull
    public String toString() {
        return "BitmapFontRenderContext(fontPath=" + this.fontPath + ", fontSize=" + this.fontSize + ", bitsPerPixel=" + this.bitsPerPixel + ")";
    }
}
