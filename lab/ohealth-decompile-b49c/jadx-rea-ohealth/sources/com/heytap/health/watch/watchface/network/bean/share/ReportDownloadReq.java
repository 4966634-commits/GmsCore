package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.nearx.track.internal.storage.db.common.entity.AppConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jn\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0007HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006("}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ReportDownloadReq;", "", "shareId", "", "shareCode", "deviceId", "deviceType", "", "deviceModel", "firmwareVersion", "healthAppVersion", AppConfig.CHANNEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getShareId", "()Ljava/lang/String;", "getShareCode", "getDeviceId", "getDeviceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDeviceModel", "getFirmwareVersion", "getHealthAppVersion", "getChannel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/heytap/health/watch/watchface/network/bean/share/ReportDownloadReq;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ReportDownloadReq {
    public static final int $stable = 0;

    @Nullable
    private final String channel;

    @Nullable
    private final String deviceId;

    @Nullable
    private final String deviceModel;

    @Nullable
    private final Integer deviceType;

    @Nullable
    private final Integer firmwareVersion;

    @Nullable
    private final Integer healthAppVersion;

    @Nullable
    private final String shareCode;

    @Nullable
    private final String shareId;

    public ReportDownloadReq() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ ReportDownloadReq copy$default(ReportDownloadReq reportDownloadReq, String str, String str2, String str3, Integer num, String str4, Integer num2, Integer num3, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reportDownloadReq.shareId;
        }
        if ((i & 2) != 0) {
            str2 = reportDownloadReq.shareCode;
        }
        if ((i & 4) != 0) {
            str3 = reportDownloadReq.deviceId;
        }
        if ((i & 8) != 0) {
            num = reportDownloadReq.deviceType;
        }
        if ((i & 16) != 0) {
            str4 = reportDownloadReq.deviceModel;
        }
        if ((i & 32) != 0) {
            num2 = reportDownloadReq.firmwareVersion;
        }
        if ((i & 64) != 0) {
            num3 = reportDownloadReq.healthAppVersion;
        }
        if ((i & 128) != 0) {
            str5 = reportDownloadReq.channel;
        }
        Integer num4 = num3;
        String str6 = str5;
        String str7 = str4;
        Integer num5 = num2;
        return reportDownloadReq.copy(str, str2, str3, num, str7, num5, num4, str6);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getShareId() {
        return this.shareId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Integer getHealthAppVersion() {
        return this.healthAppVersion;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getChannel() {
        return this.channel;
    }

    @NotNull
    public final ReportDownloadReq copy(@Nullable String shareId, @Nullable String shareCode, @Nullable String deviceId, @Nullable Integer deviceType, @Nullable String deviceModel, @Nullable Integer firmwareVersion, @Nullable Integer healthAppVersion, @Nullable String channel) {
        return new ReportDownloadReq(shareId, shareCode, deviceId, deviceType, deviceModel, firmwareVersion, healthAppVersion, channel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportDownloadReq)) {
            return false;
        }
        ReportDownloadReq reportDownloadReq = (ReportDownloadReq) other;
        return Intrinsics.areEqual(this.shareId, reportDownloadReq.shareId) && Intrinsics.areEqual(this.shareCode, reportDownloadReq.shareCode) && Intrinsics.areEqual(this.deviceId, reportDownloadReq.deviceId) && Intrinsics.areEqual(this.deviceType, reportDownloadReq.deviceType) && Intrinsics.areEqual(this.deviceModel, reportDownloadReq.deviceModel) && Intrinsics.areEqual(this.firmwareVersion, reportDownloadReq.firmwareVersion) && Intrinsics.areEqual(this.healthAppVersion, reportDownloadReq.healthAppVersion) && Intrinsics.areEqual(this.channel, reportDownloadReq.channel);
    }

    @Nullable
    public final String getChannel() {
        return this.channel;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final Integer getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @Nullable
    public final Integer getHealthAppVersion() {
        return this.healthAppVersion;
    }

    @Nullable
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    public final String getShareId() {
        return this.shareId;
    }

    public int hashCode() {
        String str = this.shareId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shareCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.deviceType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.deviceModel;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.firmwareVersion;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.healthAppVersion;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str5 = this.channel;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReportDownloadReq(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", deviceId=" + this.deviceId + ", deviceType=" + this.deviceType + ", deviceModel=" + this.deviceModel + ", firmwareVersion=" + this.firmwareVersion + ", healthAppVersion=" + this.healthAppVersion + ", channel=" + this.channel + ")";
    }

    public ReportDownloadReq(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str5) {
        this.shareId = str;
        this.shareCode = str2;
        this.deviceId = str3;
        this.deviceType = num;
        this.deviceModel = str4;
        this.firmwareVersion = num2;
        this.healthAppVersion = num3;
        this.channel = str5;
    }

    public /* synthetic */ ReportDownloadReq(String str, String str2, String str3, Integer num, String str4, Integer num2, Integer num3, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : num3, (i & 128) != 0 ? null : str5);
    }
}
