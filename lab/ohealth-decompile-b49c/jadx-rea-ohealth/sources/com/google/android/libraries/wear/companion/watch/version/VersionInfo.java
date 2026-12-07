package com.google.android.libraries.wear.companion.watch.version;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/version/VersionInfo;", "", "wearAndroidSdkVersion", "", "wcsVersionName", "", "buildFingerprint", "buildType", "buildNumber", "serialNumber", "gmsCoreVersionName", "sku", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWearAndroidSdkVersion", "()I", "getWcsVersionName", "()Ljava/lang/String;", "getBuildFingerprint", "getBuildType", "getBuildNumber", "getSerialNumber", "getGmsCoreVersionName", "getSku", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "java.com.google.android.libraries.wear.companion.watch.version_version"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class VersionInfo {

    /* renamed from: zza, reason: from toString */
    private final int wearAndroidSdkVersion;

    /* renamed from: zzb, reason: from toString */
    private final String wcsVersionName;

    /* renamed from: zzc, reason: from toString */
    private final String buildFingerprint;

    /* renamed from: zzd, reason: from toString */
    private final String buildType;

    /* renamed from: zze, reason: from toString */
    private final String buildNumber;

    /* renamed from: zzf, reason: from toString */
    private final String serialNumber;

    /* renamed from: zzg, reason: from toString */
    private final String gmsCoreVersionName;

    /* renamed from: zzh, reason: from toString */
    private final String sku;

    public VersionInfo(int i, String wcsVersionName, String buildFingerprint, String buildType, String buildNumber, String serialNumber, String gmsCoreVersionName, String sku) {
        Intrinsics.checkNotNullParameter(wcsVersionName, "wcsVersionName");
        Intrinsics.checkNotNullParameter(buildFingerprint, "buildFingerprint");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildNumber, "buildNumber");
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(gmsCoreVersionName, "gmsCoreVersionName");
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.wearAndroidSdkVersion = i;
        this.wcsVersionName = wcsVersionName;
        this.buildFingerprint = buildFingerprint;
        this.buildType = buildType;
        this.buildNumber = buildNumber;
        this.serialNumber = serialNumber;
        this.gmsCoreVersionName = gmsCoreVersionName;
        this.sku = sku;
    }

    public static /* synthetic */ VersionInfo copy$default(VersionInfo versionInfo, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = versionInfo.wearAndroidSdkVersion;
        }
        if ((i2 & 2) != 0) {
            str = versionInfo.wcsVersionName;
        }
        if ((i2 & 4) != 0) {
            str2 = versionInfo.buildFingerprint;
        }
        if ((i2 & 8) != 0) {
            str3 = versionInfo.buildType;
        }
        if ((i2 & 16) != 0) {
            str4 = versionInfo.buildNumber;
        }
        if ((i2 & 32) != 0) {
            str5 = versionInfo.serialNumber;
        }
        if ((i2 & 64) != 0) {
            str6 = versionInfo.gmsCoreVersionName;
        }
        if ((i2 & 128) != 0) {
            str7 = versionInfo.sku;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return versionInfo.copy(i, str, str2, str3, str10, str11, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWearAndroidSdkVersion() {
        return this.wearAndroidSdkVersion;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWcsVersionName() {
        return this.wcsVersionName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBuildFingerprint() {
        return this.buildFingerprint;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBuildType() {
        return this.buildType;
    }

    /* renamed from: component5, reason: from getter */
    public final String getBuildNumber() {
        return this.buildNumber;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    /* renamed from: component7, reason: from getter */
    public final String getGmsCoreVersionName() {
        return this.gmsCoreVersionName;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    public final VersionInfo copy(int wearAndroidSdkVersion, String wcsVersionName, String buildFingerprint, String buildType, String buildNumber, String serialNumber, String gmsCoreVersionName, String sku) {
        Intrinsics.checkNotNullParameter(wcsVersionName, "wcsVersionName");
        Intrinsics.checkNotNullParameter(buildFingerprint, "buildFingerprint");
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(buildNumber, "buildNumber");
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(gmsCoreVersionName, "gmsCoreVersionName");
        Intrinsics.checkNotNullParameter(sku, "sku");
        return new VersionInfo(wearAndroidSdkVersion, wcsVersionName, buildFingerprint, buildType, buildNumber, serialNumber, gmsCoreVersionName, sku);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionInfo)) {
            return false;
        }
        VersionInfo versionInfo = (VersionInfo) other;
        return this.wearAndroidSdkVersion == versionInfo.wearAndroidSdkVersion && Intrinsics.areEqual(this.wcsVersionName, versionInfo.wcsVersionName) && Intrinsics.areEqual(this.buildFingerprint, versionInfo.buildFingerprint) && Intrinsics.areEqual(this.buildType, versionInfo.buildType) && Intrinsics.areEqual(this.buildNumber, versionInfo.buildNumber) && Intrinsics.areEqual(this.serialNumber, versionInfo.serialNumber) && Intrinsics.areEqual(this.gmsCoreVersionName, versionInfo.gmsCoreVersionName) && Intrinsics.areEqual(this.sku, versionInfo.sku);
    }

    public final String getBuildFingerprint() {
        return this.buildFingerprint;
    }

    public final String getBuildNumber() {
        return this.buildNumber;
    }

    public final String getBuildType() {
        return this.buildType;
    }

    public final String getGmsCoreVersionName() {
        return this.gmsCoreVersionName;
    }

    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public final String getSku() {
        return this.sku;
    }

    public final String getWcsVersionName() {
        return this.wcsVersionName;
    }

    public final int getWearAndroidSdkVersion() {
        return this.wearAndroidSdkVersion;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.wearAndroidSdkVersion) * 31) + this.wcsVersionName.hashCode()) * 31) + this.buildFingerprint.hashCode()) * 31) + this.buildType.hashCode()) * 31) + this.buildNumber.hashCode()) * 31) + this.serialNumber.hashCode()) * 31) + this.gmsCoreVersionName.hashCode()) * 31) + this.sku.hashCode();
    }

    public String toString() {
        int i = this.wearAndroidSdkVersion;
        int length = String.valueOf(i).length();
        String str = this.wcsVersionName;
        int length2 = String.valueOf(str).length();
        String str2 = this.buildFingerprint;
        int length3 = String.valueOf(str2).length();
        String str3 = this.buildType;
        int length4 = String.valueOf(str3).length();
        String str4 = this.buildNumber;
        int length5 = String.valueOf(str4).length();
        String str5 = this.serialNumber;
        int length6 = String.valueOf(str5).length();
        String str6 = this.gmsCoreVersionName;
        int length7 = String.valueOf(str6).length();
        String str7 = this.sku;
        StringBuilder sb = new StringBuilder(length + 51 + length2 + 19 + length3 + 12 + length4 + 14 + length5 + 15 + length6 + 21 + length7 + 6 + String.valueOf(str7).length() + 1);
        sb.append("VersionInfo(wearAndroidSdkVersion=");
        sb.append(i);
        sb.append(", wcsVersionName=");
        sb.append(str);
        sb.append(", buildFingerprint=");
        sb.append(str2);
        sb.append(", buildType=");
        sb.append(str3);
        sb.append(", buildNumber=");
        sb.append(str4);
        sb.append(", serialNumber=");
        sb.append(str5);
        sb.append(", gmsCoreVersionName=");
        sb.append(str6);
        sb.append(", sku=");
        sb.append(str7);
        sb.append(")");
        return sb.toString();
    }
}
