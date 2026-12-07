package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0014*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010!R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010)\u001a\u0004\b,\u0010!\"\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b+\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b/\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b6\u0010!R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b5\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010)\u001a\u0004\b7\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010)\u001a\u0004\b4\u0010!R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u00102\u001a\u0004\b(\u0010#R\u0017\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b8\u0010#R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b1\u0010\u001c¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/mab;", "", "", "processName", "regionCode", DBTableConstants.DisturbSleep.PACKAGE_NAME, "", "version_code", "build_number", "channel_id", "platform_brand", "platform_android_version", "platform_os_version", "model", DomainUnitEntity.COLUMN_ADG, "preview", "", "map", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/util/Map;)V", ExifInterface.GPS_DIRECTION_TRUE, "len", "curr", "default", "q", "(IILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", TtmlNode.TAG_P, "()Ljava/util/Map;", ResourcesUtil.ResourceType.DIMEN, "n", "(I)Lcom/oplus/aiunit/vision/mab;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "k", "b", CmcdData.STREAM_TYPE_LIVE, "o", "(Ljava/lang/String;)V", "c", "f", "d", "I", CmcdData.OBJECT_TYPE_MANIFEST, "e", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "Ljava/util/Map;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.mab, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class MatchConditions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String processName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public String regionCode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String package_name;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int version_code;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String build_number;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String channel_id;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String platform_brand;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int platform_android_version;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String platform_os_version;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String model;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int adg;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int preview;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> map;

    public MatchConditions(@NotNull String processName, @NotNull String regionCode, @NotNull String package_name, int i, @NotNull String build_number, @NotNull String channel_id, @NotNull String platform_brand, int i2, @NotNull String platform_os_version, @NotNull String model, int i3, int i4, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(processName, "processName");
        Intrinsics.checkParameterIsNotNull(regionCode, "regionCode");
        Intrinsics.checkParameterIsNotNull(package_name, "package_name");
        Intrinsics.checkParameterIsNotNull(build_number, "build_number");
        Intrinsics.checkParameterIsNotNull(channel_id, "channel_id");
        Intrinsics.checkParameterIsNotNull(platform_brand, "platform_brand");
        Intrinsics.checkParameterIsNotNull(platform_os_version, "platform_os_version");
        Intrinsics.checkParameterIsNotNull(model, "model");
        Intrinsics.checkParameterIsNotNull(map, "map");
        this.processName = processName;
        this.regionCode = regionCode;
        this.package_name = package_name;
        this.version_code = i;
        this.build_number = build_number;
        this.channel_id = channel_id;
        this.platform_brand = platform_brand;
        this.platform_android_version = i2;
        this.platform_os_version = platform_os_version;
        this.model = model;
        this.adg = i3;
        this.preview = i4;
        this.map = map;
    }

    /* renamed from: a, reason: from getter */
    public final int getAdg() {
        return this.adg;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBuild_number() {
        return this.build_number;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getChannel_id() {
        return this.channel_id;
    }

    @NotNull
    public final Map<String, String> d() {
        return this.map;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchConditions)) {
            return false;
        }
        MatchConditions matchConditions = (MatchConditions) other;
        return Intrinsics.areEqual(this.processName, matchConditions.processName) && Intrinsics.areEqual(this.regionCode, matchConditions.regionCode) && Intrinsics.areEqual(this.package_name, matchConditions.package_name) && this.version_code == matchConditions.version_code && Intrinsics.areEqual(this.build_number, matchConditions.build_number) && Intrinsics.areEqual(this.channel_id, matchConditions.channel_id) && Intrinsics.areEqual(this.platform_brand, matchConditions.platform_brand) && this.platform_android_version == matchConditions.platform_android_version && Intrinsics.areEqual(this.platform_os_version, matchConditions.platform_os_version) && Intrinsics.areEqual(this.model, matchConditions.model) && this.adg == matchConditions.adg && this.preview == matchConditions.preview && Intrinsics.areEqual(this.map, matchConditions.map);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPackage_name() {
        return this.package_name;
    }

    /* renamed from: g, reason: from getter */
    public final int getPlatform_android_version() {
        return this.platform_android_version;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    public int hashCode() {
        String str = this.processName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.regionCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.package_name;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.version_code)) * 31;
        String str4 = this.build_number;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.channel_id;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.platform_brand;
        int iHashCode6 = (((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + Integer.hashCode(this.platform_android_version)) * 31;
        String str7 = this.platform_os_version;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.model;
        int iHashCode8 = (((((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + Integer.hashCode(this.adg)) * 31) + Integer.hashCode(this.preview)) * 31;
        Map<String, String> map = this.map;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    /* renamed from: j, reason: from getter */
    public final int getPreview() {
        return this.preview;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getProcessName() {
        return this.processName;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRegionCode() {
        return this.regionCode;
    }

    /* renamed from: m, reason: from getter */
    public final int getVersion_code() {
        return this.version_code;
    }

    @NotNull
    public final MatchConditions n(int dimen) {
        return dimen <= 0 ? this : new MatchConditions(this.processName, (String) q(dimen, 9, this.regionCode, ""), (String) q(dimen, 0, this.package_name, ""), ((Number) q(dimen, 1, Integer.valueOf(this.version_code), 0)).intValue(), (String) q(dimen, 2, this.build_number, ""), (String) q(dimen, 3, this.channel_id, ""), (String) q(dimen, 4, this.platform_brand, ""), ((Number) q(dimen, 6, Integer.valueOf(this.platform_android_version), 0)).intValue(), (String) q(dimen, 5, this.platform_os_version, ""), (String) q(dimen, 7, this.model, ""), ((Number) q(dimen, 10, Integer.valueOf(this.adg), 0)).intValue(), this.preview, this.map);
    }

    public final void o(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.regionCode = str;
    }

    @NotNull
    public final Map<String, String> p() {
        return MapsKt.plus(MapsKt.mapOf(TuplesKt.to("processName", this.processName), TuplesKt.to("regionCode", this.regionCode), TuplesKt.to(DBTableConstants.DisturbSleep.PACKAGE_NAME, this.package_name), TuplesKt.to("version_code", String.valueOf(this.version_code)), TuplesKt.to("build_number", this.build_number), TuplesKt.to("channel_id", this.channel_id), TuplesKt.to("platform_brand", this.platform_brand), TuplesKt.to("platform_android_version", String.valueOf(this.platform_android_version)), TuplesKt.to("platform_os_version", this.platform_os_version), TuplesKt.to("model", this.model), TuplesKt.to("preview", String.valueOf(this.preview)), TuplesKt.to("adg_model", String.valueOf(this.adg))), this.map);
    }

    public final <T> T q(int i, int i2, T t, T t2) {
        return ((i >> i2) & 1) == 0 ? t : t2;
    }

    @NotNull
    public String toString() {
        return "MatchConditions(processName=" + this.processName + ", regionCode=" + this.regionCode + ", package_name=" + this.package_name + ", version_code=" + this.version_code + ", build_number=" + this.build_number + ", channel_id=" + this.channel_id + ", platform_brand=" + this.platform_brand + ", platform_android_version=" + this.platform_android_version + ", platform_os_version=" + this.platform_os_version + ", model=" + this.model + ", adg=" + this.adg + ", preview=" + this.preview + ", map=" + this.map + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MatchConditions(String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, String str7, String str8, int i3, int i4, Map map, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        String str11 = (i5 & 2) != 0 ? "CN" : str2;
        int i6 = (i5 & 8) != 0 ? 0 : i;
        String str12 = (i5 & 16) != 0 ? "" : str4;
        String str13 = (i5 & 32) != 0 ? "" : str5;
        if ((i5 & 64) != 0) {
            String str14 = Build.BRAND;
            Intrinsics.checkExpressionValueIsNotNull(str14, "Build.BRAND");
            str9 = str14;
        } else {
            str9 = str6;
        }
        int i7 = (i5 & 128) != 0 ? Build.VERSION.SDK_INT : i2;
        if ((i5 & 512) != 0) {
            String str15 = Build.MODEL;
            Intrinsics.checkExpressionValueIsNotNull(str15, "Build.MODEL");
            str10 = str15;
        } else {
            str10 = str8;
        }
        this(str, str11, str3, i6, str12, str13, str9, i7, str7, str10, (i5 & 1024) != 0 ? 0 : i3, (i5 & 2048) != 0 ? oim.b.c("debug.heytap.cloudconfig.preview", false) ? 1 : 0 : i4, (i5 & 4096) != 0 ? new ConcurrentHashMap() : map);
    }
}
