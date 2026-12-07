package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\rR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/w32;", "", "", "productId", "channelId", "buildNo", "region", DomainUnitEntity.COLUMN_ADG, "", "customParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getProductId", "b", "getChannelId", "c", "getBuildNo", "d", "getRegion", "e", "getAdg", "f", "Ljava/util/Map;", "getCustomParams", "()Ljava/util/Map;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.w32, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class BuildKey {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String productId;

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
    @NotNull
    public final String adg;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> customParams;

    public BuildKey(@NotNull String productId, @NotNull String channelId, @NotNull String buildNo, @NotNull String region, @NotNull String adg, @NotNull Map<String, String> customParams) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Intrinsics.checkParameterIsNotNull(channelId, "channelId");
        Intrinsics.checkParameterIsNotNull(buildNo, "buildNo");
        Intrinsics.checkParameterIsNotNull(region, "region");
        Intrinsics.checkParameterIsNotNull(adg, "adg");
        Intrinsics.checkParameterIsNotNull(customParams, "customParams");
        this.productId = productId;
        this.channelId = channelId;
        this.buildNo = buildNo;
        this.region = region;
        this.adg = adg;
        this.customParams = customParams;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildKey)) {
            return false;
        }
        BuildKey buildKey = (BuildKey) other;
        return Intrinsics.areEqual(this.productId, buildKey.productId) && Intrinsics.areEqual(this.channelId, buildKey.channelId) && Intrinsics.areEqual(this.buildNo, buildKey.buildNo) && Intrinsics.areEqual(this.region, buildKey.region) && Intrinsics.areEqual(this.adg, buildKey.adg) && Intrinsics.areEqual(this.customParams, buildKey.customParams);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.channelId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.buildNo;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.region;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.adg;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Map<String, String> map = this.customParams;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BuildKey(productId=" + this.productId + ", channelId=" + this.channelId + ", buildNo=" + this.buildNo + ", region=" + this.region + ", adg=" + this.adg + ", customParams=" + this.customParams + ")";
    }
}
