package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b%\u0010\u0018¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/bmd;", "", "", "name", "packageName", "version", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;", "licenseKey", "uri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "b", "getPackageName", "setPackageName", "c", "getVersion", "setVersion", "d", "Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;", "()Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;", "setLicenseKey", "(Lcom/google/android/libraries/wear/companion/watchlicenses/LicenseKey;)V", "e", "setUri", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bmd, reason: from toString */
/* loaded from: classes11.dex */
public final /* data */ class OpenSourceBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public String packageName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public String version;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public LicenseKey licenseKey;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public String uri;

    public OpenSourceBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull LicenseKey licenseKey, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(licenseKey, "licenseKey");
        this.name = str;
        this.packageName = str2;
        this.version = str3;
        this.licenseKey = licenseKey;
        this.uri = str4;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LicenseKey getLicenseKey() {
        return this.licenseKey;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenSourceBean)) {
            return false;
        }
        OpenSourceBean openSourceBean = (OpenSourceBean) other;
        return Intrinsics.areEqual(this.name, openSourceBean.name) && Intrinsics.areEqual(this.packageName, openSourceBean.packageName) && Intrinsics.areEqual(this.version, openSourceBean.version) && Intrinsics.areEqual(this.licenseKey, openSourceBean.licenseKey) && Intrinsics.areEqual(this.uri, openSourceBean.uri);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.licenseKey.hashCode()) * 31;
        String str4 = this.uri;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OpenSourceBean(name=" + this.name + ", packageName=" + this.packageName + ", version=" + this.version + ", licenseKey=" + this.licenseKey + ", uri=" + this.uri + ")";
    }

    public /* synthetic */ OpenSourceBean(String str, String str2, String str3, LicenseKey licenseKey, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, licenseKey, (i & 16) != 0 ? null : str4);
    }
}
