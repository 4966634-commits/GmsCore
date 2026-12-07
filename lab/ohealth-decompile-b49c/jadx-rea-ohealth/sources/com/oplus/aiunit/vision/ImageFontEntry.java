package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/e1a;", "", "", "format", "unicode", "pic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getFormat", "b", "c", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.e1a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ImageFontEntry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String format;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String unicode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pic;

    public ImageFontEntry(@NotNull String format, @NotNull String unicode, @NotNull String pic) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(unicode, "unicode");
        Intrinsics.checkNotNullParameter(pic, "pic");
        this.format = format;
        this.unicode = unicode;
        this.pic = pic;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUnicode() {
        return this.unicode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageFontEntry)) {
            return false;
        }
        ImageFontEntry imageFontEntry = (ImageFontEntry) other;
        return Intrinsics.areEqual(this.format, imageFontEntry.format) && Intrinsics.areEqual(this.unicode, imageFontEntry.unicode) && Intrinsics.areEqual(this.pic, imageFontEntry.pic);
    }

    public int hashCode() {
        return (((this.format.hashCode() * 31) + this.unicode.hashCode()) * 31) + this.pic.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImageFontEntry(format=" + this.format + ", unicode=" + this.unicode + ", pic=" + this.pic + ")";
    }
}
