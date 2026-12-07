package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/egl;", "", "", "packKey", "", "languageId", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.egl, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class StrBinLanguageSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int languageId;

    public StrBinLanguageSpec(@NotNull String packKey, int i) {
        Intrinsics.checkNotNullParameter(packKey, "packKey");
        this.packKey = packKey;
        this.languageId = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getLanguageId() {
        return this.languageId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPackKey() {
        return this.packKey;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrBinLanguageSpec)) {
            return false;
        }
        StrBinLanguageSpec strBinLanguageSpec = (StrBinLanguageSpec) other;
        return Intrinsics.areEqual(this.packKey, strBinLanguageSpec.packKey) && this.languageId == strBinLanguageSpec.languageId;
    }

    public int hashCode() {
        return (this.packKey.hashCode() * 31) + Integer.hashCode(this.languageId);
    }

    @NotNull
    public String toString() {
        return "StrBinLanguageSpec(packKey=" + this.packKey + ", languageId=" + this.languageId + ")";
    }
}
