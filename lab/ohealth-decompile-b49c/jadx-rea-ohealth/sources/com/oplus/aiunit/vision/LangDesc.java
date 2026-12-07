package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/vqa;", "", "", "en", "cn", "hk", "tw", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.vqa, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LangDesc {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("en")
    @NotNull
    private final String en;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("zh_CN")
    @NotNull
    private final String cn;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("zh_HK")
    @NotNull
    private final String hk;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("zh_TW")
    @NotNull
    private final String tw;

    public LangDesc(@NotNull String en, @NotNull String cn, @NotNull String hk, @NotNull String tw) {
        Intrinsics.checkNotNullParameter(en, "en");
        Intrinsics.checkNotNullParameter(cn, "cn");
        Intrinsics.checkNotNullParameter(hk, "hk");
        Intrinsics.checkNotNullParameter(tw, "tw");
        this.en = en;
        this.cn = cn;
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
        if (!(other instanceof LangDesc)) {
            return false;
        }
        LangDesc langDesc = (LangDesc) other;
        return Intrinsics.areEqual(this.en, langDesc.en) && Intrinsics.areEqual(this.cn, langDesc.cn) && Intrinsics.areEqual(this.hk, langDesc.hk) && Intrinsics.areEqual(this.tw, langDesc.tw);
    }

    public int hashCode() {
        return (((((this.en.hashCode() * 31) + this.cn.hashCode()) * 31) + this.hk.hashCode()) * 31) + this.tw.hashCode();
    }

    @NotNull
    public String toString() {
        return "LangDesc(en=" + this.en + ", cn=" + this.cn + ", hk=" + this.hk + ", tw=" + this.tw + ")";
    }
}
