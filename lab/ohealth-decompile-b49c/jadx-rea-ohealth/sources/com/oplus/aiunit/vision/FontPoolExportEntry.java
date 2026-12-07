package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/b48;", "", "", "id", "rawValue", "fontValue", "fontRelativePath", "", "size", "", "isImageFont", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "getRawValue", "c", "getFontValue", "d", "e", "I", "f", "Z", "()Z", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.b48, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class FontPoolExportEntry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String rawValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fontValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String fontRelativePath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int size;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isImageFont;

    public FontPoolExportEntry(@NotNull String id, @NotNull String rawValue, @NotNull String fontValue, @Nullable String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        Intrinsics.checkNotNullParameter(fontValue, "fontValue");
        this.id = id;
        this.rawValue = rawValue;
        this.fontValue = fontValue;
        this.fontRelativePath = str;
        this.size = i;
        this.isImageFont = z;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final String getFontRelativePath() {
        return this.fontRelativePath;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsImageFont() {
        return this.isImageFont;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontPoolExportEntry)) {
            return false;
        }
        FontPoolExportEntry fontPoolExportEntry = (FontPoolExportEntry) other;
        return Intrinsics.areEqual(this.id, fontPoolExportEntry.id) && Intrinsics.areEqual(this.rawValue, fontPoolExportEntry.rawValue) && Intrinsics.areEqual(this.fontValue, fontPoolExportEntry.fontValue) && Intrinsics.areEqual(this.fontRelativePath, fontPoolExportEntry.fontRelativePath) && this.size == fontPoolExportEntry.size && this.isImageFont == fontPoolExportEntry.isImageFont;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.rawValue.hashCode()) * 31) + this.fontValue.hashCode()) * 31;
        String str = this.fontRelativePath;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.size)) * 31;
        boolean z = this.isImageFont;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "FontPoolExportEntry(id=" + this.id + ", rawValue=" + this.rawValue + ", fontValue=" + this.fontValue + ", fontRelativePath=" + this.fontRelativePath + ", size=" + this.size + ", isImageFont=" + this.isImageFont + ")";
    }
}
