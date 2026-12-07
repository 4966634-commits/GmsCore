package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b:\b\u0087\b\u0018\u00002\u00020\u0001Bÿ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u001aHÆ\u0003J\u0086\u0002\u0010N\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001¢\u0006\u0002\u0010OJ\u0013\u0010P\u001a\u00020\u001a2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020\u0007HÖ\u0001J\t\u0010S\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b%\u0010\u001eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001eR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b'\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b,\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u00102\u001a\u0004\b3\u00101R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b4\u0010\u001eR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006T"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "", "shareId", "", "shareCode", "", "shareStatus", "", "expireTime", "createTimemillis", "expireTimemillis", "updateTimemillis", "unavailableReason", "resourceUrl", "coverUrl", "dialName", "appId", ServiceNodeBundleKeys.DEVICE_NAME, "deviceSeriesName", "deviceModel", "deviceType", "wfType", "versionId", "templateId", "userName", "available", "", "<init>", "(Ljava/lang/Long;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V", "getShareId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getShareCode", "()Ljava/lang/String;", "getShareStatus", "()I", "getExpireTime", "getCreateTimemillis", "getExpireTimemillis", "getUpdateTimemillis", "getUnavailableReason", "getResourceUrl", "getCoverUrl", "getDialName", "getAppId", "getDeviceName", "getDeviceSeriesName", "getDeviceModel", "getDeviceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWfType", "getVersionId", "getTemplateId", "getUserName", "getAvailable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/Long;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ShareStatusResp {
    public static final int $stable = 0;

    @Nullable
    private final Long appId;
    private final boolean available;

    @Nullable
    private final String coverUrl;

    @Nullable
    private final Long createTimemillis;

    @Nullable
    private final String deviceModel;

    @Nullable
    private final String deviceName;

    @Nullable
    private final String deviceSeriesName;

    @Nullable
    private final Integer deviceType;

    @Nullable
    private final String dialName;

    @Nullable
    private final String expireTime;

    @Nullable
    private final Long expireTimemillis;

    @Nullable
    private final String resourceUrl;

    @Nullable
    private final String shareCode;

    @Nullable
    private final Long shareId;
    private final int shareStatus;

    @Nullable
    private final String templateId;

    @Nullable
    private final String unavailableReason;

    @Nullable
    private final Long updateTimemillis;

    @Nullable
    private final String userName;

    @Nullable
    private final Long versionId;

    @Nullable
    private final Integer wfType;

    public ShareStatusResp() {
        this(null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 2097151, null);
    }

    public static /* synthetic */ ShareStatusResp copy$default(ShareStatusResp shareStatusResp, Long l, String str, int i, String str2, Long l2, Long l3, Long l4, String str3, String str4, String str5, String str6, Long l5, String str7, String str8, String str9, Integer num, Integer num2, Long l6, String str10, String str11, boolean z, int i2, Object obj) {
        boolean z2;
        String str12;
        Long l7 = (i2 & 1) != 0 ? shareStatusResp.shareId : l;
        String str13 = (i2 & 2) != 0 ? shareStatusResp.shareCode : str;
        int i3 = (i2 & 4) != 0 ? shareStatusResp.shareStatus : i;
        String str14 = (i2 & 8) != 0 ? shareStatusResp.expireTime : str2;
        Long l8 = (i2 & 16) != 0 ? shareStatusResp.createTimemillis : l2;
        Long l9 = (i2 & 32) != 0 ? shareStatusResp.expireTimemillis : l3;
        Long l10 = (i2 & 64) != 0 ? shareStatusResp.updateTimemillis : l4;
        String str15 = (i2 & 128) != 0 ? shareStatusResp.unavailableReason : str3;
        String str16 = (i2 & 256) != 0 ? shareStatusResp.resourceUrl : str4;
        String str17 = (i2 & 512) != 0 ? shareStatusResp.coverUrl : str5;
        String str18 = (i2 & 1024) != 0 ? shareStatusResp.dialName : str6;
        Long l11 = (i2 & 2048) != 0 ? shareStatusResp.appId : l5;
        String str19 = (i2 & 4096) != 0 ? shareStatusResp.deviceName : str7;
        String str20 = (i2 & 8192) != 0 ? shareStatusResp.deviceSeriesName : str8;
        Long l12 = l7;
        String str21 = (i2 & 16384) != 0 ? shareStatusResp.deviceModel : str9;
        Integer num3 = (i2 & 32768) != 0 ? shareStatusResp.deviceType : num;
        Integer num4 = (i2 & 65536) != 0 ? shareStatusResp.wfType : num2;
        Long l13 = (i2 & 131072) != 0 ? shareStatusResp.versionId : l6;
        String str22 = (i2 & 262144) != 0 ? shareStatusResp.templateId : str10;
        String str23 = (i2 & 524288) != 0 ? shareStatusResp.userName : str11;
        if ((i2 & 1048576) != 0) {
            str12 = str23;
            z2 = shareStatusResp.available;
        } else {
            z2 = z;
            str12 = str23;
        }
        return shareStatusResp.copy(l12, str13, i3, str14, l8, l9, l10, str15, str16, str17, str18, l11, str19, str20, str21, num3, num4, l13, str22, str12, z2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getShareId() {
        return this.shareId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getDialName() {
        return this.dialName;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final Long getAppId() {
        return this.appId;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final String getDeviceSeriesName() {
        return this.deviceSeriesName;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Integer getWfType() {
        return this.wfType;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Long getVersionId() {
        return this.versionId;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component21, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component3, reason: from getter */
    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Long getCreateTimemillis() {
        return this.createTimemillis;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Long getExpireTimemillis() {
        return this.expireTimemillis;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Long getUpdateTimemillis() {
        return this.updateTimemillis;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @NotNull
    public final ShareStatusResp copy(@Nullable Long shareId, @Nullable String shareCode, int shareStatus, @Nullable String expireTime, @Nullable Long createTimemillis, @Nullable Long expireTimemillis, @Nullable Long updateTimemillis, @Nullable String unavailableReason, @Nullable String resourceUrl, @Nullable String coverUrl, @Nullable String dialName, @Nullable Long appId, @Nullable String deviceName, @Nullable String deviceSeriesName, @Nullable String deviceModel, @Nullable Integer deviceType, @Nullable Integer wfType, @Nullable Long versionId, @Nullable String templateId, @Nullable String userName, boolean available) {
        return new ShareStatusResp(shareId, shareCode, shareStatus, expireTime, createTimemillis, expireTimemillis, updateTimemillis, unavailableReason, resourceUrl, coverUrl, dialName, appId, deviceName, deviceSeriesName, deviceModel, deviceType, wfType, versionId, templateId, userName, available);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareStatusResp)) {
            return false;
        }
        ShareStatusResp shareStatusResp = (ShareStatusResp) other;
        return Intrinsics.areEqual(this.shareId, shareStatusResp.shareId) && Intrinsics.areEqual(this.shareCode, shareStatusResp.shareCode) && this.shareStatus == shareStatusResp.shareStatus && Intrinsics.areEqual(this.expireTime, shareStatusResp.expireTime) && Intrinsics.areEqual(this.createTimemillis, shareStatusResp.createTimemillis) && Intrinsics.areEqual(this.expireTimemillis, shareStatusResp.expireTimemillis) && Intrinsics.areEqual(this.updateTimemillis, shareStatusResp.updateTimemillis) && Intrinsics.areEqual(this.unavailableReason, shareStatusResp.unavailableReason) && Intrinsics.areEqual(this.resourceUrl, shareStatusResp.resourceUrl) && Intrinsics.areEqual(this.coverUrl, shareStatusResp.coverUrl) && Intrinsics.areEqual(this.dialName, shareStatusResp.dialName) && Intrinsics.areEqual(this.appId, shareStatusResp.appId) && Intrinsics.areEqual(this.deviceName, shareStatusResp.deviceName) && Intrinsics.areEqual(this.deviceSeriesName, shareStatusResp.deviceSeriesName) && Intrinsics.areEqual(this.deviceModel, shareStatusResp.deviceModel) && Intrinsics.areEqual(this.deviceType, shareStatusResp.deviceType) && Intrinsics.areEqual(this.wfType, shareStatusResp.wfType) && Intrinsics.areEqual(this.versionId, shareStatusResp.versionId) && Intrinsics.areEqual(this.templateId, shareStatusResp.templateId) && Intrinsics.areEqual(this.userName, shareStatusResp.userName) && this.available == shareStatusResp.available;
    }

    @Nullable
    public final Long getAppId() {
        return this.appId;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final Long getCreateTimemillis() {
        return this.createTimemillis;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final String getDeviceSeriesName() {
        return this.deviceSeriesName;
    }

    @Nullable
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getDialName() {
        return this.dialName;
    }

    @Nullable
    public final String getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    public final Long getExpireTimemillis() {
        return this.expireTimemillis;
    }

    @Nullable
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @Nullable
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    public final Long getShareId() {
        return this.shareId;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final String getUnavailableReason() {
        return this.unavailableReason;
    }

    @Nullable
    public final Long getUpdateTimemillis() {
        return this.updateTimemillis;
    }

    @Nullable
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    public final Long getVersionId() {
        return this.versionId;
    }

    @Nullable
    public final Integer getWfType() {
        return this.wfType;
    }

    public int hashCode() {
        Long l = this.shareId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.shareCode;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.shareStatus)) * 31;
        String str2 = this.expireTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.createTimemillis;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.expireTimemillis;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.updateTimemillis;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str3 = this.unavailableReason;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.resourceUrl;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coverUrl;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dialName;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l5 = this.appId;
        int iHashCode11 = (iHashCode10 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str7 = this.deviceName;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deviceSeriesName;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceModel;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.deviceType;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.wfType;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l6 = this.versionId;
        int iHashCode17 = (iHashCode16 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str10 = this.templateId;
        int iHashCode18 = (iHashCode17 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.userName;
        return ((iHashCode18 + (str11 != null ? str11.hashCode() : 0)) * 31) + Boolean.hashCode(this.available);
    }

    @NotNull
    public String toString() {
        return "ShareStatusResp(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", shareStatus=" + this.shareStatus + ", expireTime=" + this.expireTime + ", createTimemillis=" + this.createTimemillis + ", expireTimemillis=" + this.expireTimemillis + ", updateTimemillis=" + this.updateTimemillis + ", unavailableReason=" + this.unavailableReason + ", resourceUrl=" + this.resourceUrl + ", coverUrl=" + this.coverUrl + ", dialName=" + this.dialName + ", appId=" + this.appId + ", deviceName=" + this.deviceName + ", deviceSeriesName=" + this.deviceSeriesName + ", deviceModel=" + this.deviceModel + ", deviceType=" + this.deviceType + ", wfType=" + this.wfType + ", versionId=" + this.versionId + ", templateId=" + this.templateId + ", userName=" + this.userName + ", available=" + this.available + ")";
    }

    public ShareStatusResp(@Nullable Long l, @Nullable String str, int i, @Nullable String str2, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Long l5, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l6, @Nullable String str10, @Nullable String str11, boolean z) {
        this.shareId = l;
        this.shareCode = str;
        this.shareStatus = i;
        this.expireTime = str2;
        this.createTimemillis = l2;
        this.expireTimemillis = l3;
        this.updateTimemillis = l4;
        this.unavailableReason = str3;
        this.resourceUrl = str4;
        this.coverUrl = str5;
        this.dialName = str6;
        this.appId = l5;
        this.deviceName = str7;
        this.deviceSeriesName = str8;
        this.deviceModel = str9;
        this.deviceType = num;
        this.wfType = num2;
        this.versionId = l6;
        this.templateId = str10;
        this.userName = str11;
        this.available = z;
    }

    public /* synthetic */ ShareStatusResp(Long l, String str, int i, String str2, Long l2, Long l3, Long l4, String str3, String str4, String str5, String str6, Long l5, String str7, String str8, String str9, Integer num, Integer num2, Long l6, String str10, String str11, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : l2, (i2 & 32) != 0 ? null : l3, (i2 & 64) != 0 ? null : l4, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? null : str4, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6, (i2 & 2048) != 0 ? null : l5, (i2 & 4096) != 0 ? null : str7, (i2 & 8192) != 0 ? null : str8, (i2 & 16384) != 0 ? null : str9, (i2 & 32768) != 0 ? null : num, (i2 & 65536) != 0 ? null : num2, (i2 & 131072) != 0 ? null : l6, (i2 & 262144) != 0 ? null : str10, (i2 & 524288) != 0 ? null : str11, (i2 & 1048576) != 0 ? false : z);
    }
}
