package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/lza;", "", "", "cn", "en", "hk", "tw", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.lza, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class LocalizedText {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String en;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String hk;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tw;

    public LocalizedText(@NotNull String cn, @NotNull String en, @NotNull String hk, @NotNull String tw) {
        Intrinsics.checkNotNullParameter(cn, "cn");
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(hk, "hk");
        Intrinsics.checkNotNullParameter(tw, "tw");
        this.cn = cn;
        this.en = en;
        this.hk = hk;
        this.tw = tw;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCn() {
        return this.cn;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEn() {
        return this.en;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getHk() {
        return this.hk;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTw() {
        return this.tw;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalizedText)) {
            return false;
        }
        LocalizedText localizedText = (LocalizedText) other;
        return Intrinsics.areEqual(this.cn, localizedText.cn) && Intrinsics.areEqual(this.en, localizedText.en) && Intrinsics.areEqual(this.hk, localizedText.hk) && Intrinsics.areEqual(this.tw, localizedText.tw);
    }

    public int hashCode() {
        return (((((this.cn.hashCode() * 31) + this.en.hashCode()) * 31) + this.hk.hashCode()) * 31) + this.tw.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocalizedText(cn=" + this.cn + ", en=" + this.en + ", hk=" + this.hk + ", tw=" + this.tw + ")";
    }
}
