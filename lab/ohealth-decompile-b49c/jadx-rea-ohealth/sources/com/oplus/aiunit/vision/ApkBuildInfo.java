package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\rBG\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u000f\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001e\u0010\u0016R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b \u0010\u0014¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/eg0;", "", "", "channelId", "buildNo", "region", "", DomainUnitEntity.COLUMN_ADG, "", "customParams", "brand", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "productId", "Lcom/oplus/aiunit/vision/w32;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/w32;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductId$com_heytap_nearx_cloudconfig", "setProductId$com_heytap_nearx_cloudconfig", "b", "e", "c", "d", "g", "I", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.eg0, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class ApkBuildInfo {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String productId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String channelId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buildNo;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String region;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int adg;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> customParams;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String brand;

    public ApkBuildInfo() {
        this(null, null, null, 0, null, null, 63, null);
    }

    @NotNull
    public final BuildKey a(@NotNull String productId) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        return new BuildKey(productId, this.channelId, this.buildNo, this.region, String.valueOf(this.adg), this.customParams);
    }

    /* renamed from: b, reason: from getter */
    public final int getAdg() {
        return this.adg;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getBuildNo() {
        return this.buildNo;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApkBuildInfo)) {
            return false;
        }
        ApkBuildInfo apkBuildInfo = (ApkBuildInfo) other;
        return Intrinsics.areEqual(this.channelId, apkBuildInfo.channelId) && Intrinsics.areEqual(this.buildNo, apkBuildInfo.buildNo) && Intrinsics.areEqual(this.region, apkBuildInfo.region) && this.adg == apkBuildInfo.adg && Intrinsics.areEqual(this.customParams, apkBuildInfo.customParams) && Intrinsics.areEqual(this.brand, apkBuildInfo.brand);
    }

    @NotNull
    public final Map<String, String> f() {
        return this.customParams;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        String str = this.channelId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.buildNo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.region;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.adg)) * 31;
        Map<String, String> map = this.customParams;
        int iHashCode4 = (iHashCode3 + (map != null ? map.hashCode() : 0)) * 31;
        String str4 = this.brand;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApkBuildInfo(channelId=" + this.channelId + ", buildNo=" + this.buildNo + ", region=" + this.region + ", adg=" + this.adg + ", customParams=" + this.customParams + ", brand=" + this.brand + ")";
    }

    public ApkBuildInfo(@NotNull String channelId, @NotNull String buildNo, @NotNull String region, int i, @NotNull Map<String, String> customParams, @NotNull String brand) {
        Intrinsics.checkParameterIsNotNull(channelId, "channelId");
        Intrinsics.checkParameterIsNotNull(buildNo, "buildNo");
        Intrinsics.checkParameterIsNotNull(region, "region");
        Intrinsics.checkParameterIsNotNull(customParams, "customParams");
        Intrinsics.checkParameterIsNotNull(brand, "brand");
        this.channelId = channelId;
        this.buildNo = buildNo;
        this.region = region;
        this.adg = i;
        this.customParams = customParams;
        this.brand = brand;
        this.productId = "";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i, Map map, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i2 & 1) != 0 ? "0" : str;
        str2 = (i2 & 2) != 0 ? "0" : str2;
        str3 = (i2 & 4) != 0 ? "CN" : str3;
        i = (i2 & 8) != 0 ? 0 : i;
        map = (i2 & 16) != 0 ? new ConcurrentHashMap() : map;
        if ((i2 & 32) != 0) {
            str4 = Build.BRAND;
            Intrinsics.checkExpressionValueIsNotNull(str4, "Build.BRAND");
        }
        this(str, str2, str3, i, map, str4);
    }

    public /* synthetic */ ApkBuildInfo(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "0" : str);
    }

    public ApkBuildInfo(@NotNull String channelId) {
        Intrinsics.checkParameterIsNotNull(channelId, "channelId");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        this(channelId, "0", "CN", 0, concurrentHashMap, str);
    }

    public /* synthetic */ ApkBuildInfo(String str, String str2, String str3, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "0" : str, (i2 & 2) != 0 ? "0" : str2, (i2 & 4) != 0 ? "CN" : str3, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? new ConcurrentHashMap() : map);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ApkBuildInfo(@NotNull String channelId, @NotNull String buildNo, @NotNull String region, int i, @NotNull Map<String, String> customParams) {
        Intrinsics.checkParameterIsNotNull(channelId, "channelId");
        Intrinsics.checkParameterIsNotNull(buildNo, "buildNo");
        Intrinsics.checkParameterIsNotNull(region, "region");
        Intrinsics.checkParameterIsNotNull(customParams, "customParams");
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        this(channelId, buildNo, region, i, customParams, str);
    }
}
