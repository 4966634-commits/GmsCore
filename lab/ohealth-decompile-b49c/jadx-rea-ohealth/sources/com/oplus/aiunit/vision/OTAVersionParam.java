package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/r8d;", "", "", "autoDownload", "needSchedulerAuto", "forceRefresh", "", "language", "<init>", "(ZZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "getNeedSchedulerAuto", "c", "d", "Ljava/lang/String;", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.r8d, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class OTAVersionParam {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean autoDownload;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean needSchedulerAuto;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean forceRefresh;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String language;

    public OTAVersionParam() {
        this(false, false, false, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAutoDownload() {
        return this.autoDownload;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OTAVersionParam)) {
            return false;
        }
        OTAVersionParam oTAVersionParam = (OTAVersionParam) other;
        return this.autoDownload == oTAVersionParam.autoDownload && this.needSchedulerAuto == oTAVersionParam.needSchedulerAuto && this.forceRefresh == oTAVersionParam.forceRefresh && Intrinsics.areEqual(this.language, oTAVersionParam.language);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.autoDownload) * 31) + Boolean.hashCode(this.needSchedulerAuto)) * 31) + Boolean.hashCode(this.forceRefresh)) * 31) + this.language.hashCode();
    }

    @NotNull
    public String toString() {
        return "OTAVersionParam(autoDownload=" + this.autoDownload + ", needSchedulerAuto=" + this.needSchedulerAuto + ", forceRefresh=" + this.forceRefresh + ", language=" + this.language + ")";
    }

    public OTAVersionParam(boolean z, boolean z2, boolean z3, @NotNull String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        this.autoDownload = z;
        this.needSchedulerAuto = z2;
        this.forceRefresh = z3;
        this.language = language;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OTAVersionParam(boolean z, boolean z2, boolean z3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? true : z;
        z2 = (i & 2) != 0 ? true : z2;
        z3 = (i & 4) != 0 ? false : z3;
        if ((i & 8) != 0) {
            String strD = bra.d();
            Intrinsics.checkNotNullExpressionValue(strD, "getLanguageNoCountry(...)");
            str = StringsKt.replace$default(strD, "_", "-", false, 4, (Object) null);
        }
        this(z, z2, z3, str);
    }
}
