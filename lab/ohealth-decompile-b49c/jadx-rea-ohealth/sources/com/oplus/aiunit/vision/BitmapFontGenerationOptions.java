package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.facekit.converter.context.EncodingMode;
import com.heytap.facekit.packageBin.font.BitmapFontVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/pm1;", "", "", "fontRootDirectory", "Lcom/heytap/facekit/converter/context/EncodingMode;", "encodingMode", "Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "version", "", "bitsPerPixel", "alignBytes", "", "includeEmptyFonts", "<init>", "(Ljava/lang/String;Lcom/heytap/facekit/converter/context/EncodingMode;Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;IIZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "Lcom/heytap/facekit/converter/context/EncodingMode;", "c", "()Lcom/heytap/facekit/converter/context/EncodingMode;", "Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "f", "()Lcom/heytap/facekit/packageBin/font/BitmapFontVersion;", "I", "e", "Z", "()Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.pm1, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class BitmapFontGenerationOptions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fontRootDirectory;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EncodingMode encodingMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BitmapFontVersion version;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int bitsPerPixel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int alignBytes;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean includeEmptyFonts;

    public BitmapFontGenerationOptions(@NotNull String fontRootDirectory, @NotNull EncodingMode encodingMode, @NotNull BitmapFontVersion version, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(fontRootDirectory, "fontRootDirectory");
        Intrinsics.checkNotNullParameter(encodingMode, "encodingMode");
        Intrinsics.checkNotNullParameter(version, "version");
        this.fontRootDirectory = fontRootDirectory;
        this.encodingMode = encodingMode;
        this.version = version;
        this.bitsPerPixel = i;
        this.alignBytes = i2;
        this.includeEmptyFonts = z;
    }

    /* renamed from: a, reason: from getter */
    public final int getAlignBytes() {
        return this.alignBytes;
    }

    /* renamed from: b, reason: from getter */
    public final int getBitsPerPixel() {
        return this.bitsPerPixel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EncodingMode getEncodingMode() {
        return this.encodingMode;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getFontRootDirectory() {
        return this.fontRootDirectory;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIncludeEmptyFonts() {
        return this.includeEmptyFonts;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitmapFontGenerationOptions)) {
            return false;
        }
        BitmapFontGenerationOptions bitmapFontGenerationOptions = (BitmapFontGenerationOptions) other;
        return Intrinsics.areEqual(this.fontRootDirectory, bitmapFontGenerationOptions.fontRootDirectory) && this.encodingMode == bitmapFontGenerationOptions.encodingMode && this.version == bitmapFontGenerationOptions.version && this.bitsPerPixel == bitmapFontGenerationOptions.bitsPerPixel && this.alignBytes == bitmapFontGenerationOptions.alignBytes && this.includeEmptyFonts == bitmapFontGenerationOptions.includeEmptyFonts;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final BitmapFontVersion getVersion() {
        return this.version;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((this.fontRootDirectory.hashCode() * 31) + this.encodingMode.hashCode()) * 31) + this.version.hashCode()) * 31) + Integer.hashCode(this.bitsPerPixel)) * 31) + Integer.hashCode(this.alignBytes)) * 31;
        boolean z = this.includeEmptyFonts;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    @NotNull
    public String toString() {
        return "BitmapFontGenerationOptions(fontRootDirectory=" + this.fontRootDirectory + ", encodingMode=" + this.encodingMode + ", version=" + this.version + ", bitsPerPixel=" + this.bitsPerPixel + ", alignBytes=" + this.alignBytes + ", includeEmptyFonts=" + this.includeEmptyFonts + ")";
    }

    public /* synthetic */ BitmapFontGenerationOptions(String str, EncodingMode encodingMode, BitmapFontVersion bitmapFontVersion, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? EncodingMode.NORMAL : encodingMode, (i3 & 4) != 0 ? BitmapFontVersion.V24 : bitmapFontVersion, (i3 & 8) != 0 ? 8 : i, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? false : z);
    }
}
