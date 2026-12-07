package com.heytap.health.watchface.network.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.oplus.aiunit.vision.xci;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\bJ\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bå\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010C\u001a\u00020\u0007HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#Jì\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0007HÖ\u0001J\t\u0010U\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b-\u0010#R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010+\u001a\u0004\b.\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b3\u0010#R\u0011\u00104\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b5\u0010\u001fR\u0013\u00106\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u001dR\u0011\u00108\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b9\u0010\u001fR\u0013\u0010:\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b;\u0010#¨\u0006V"}, d2 = {"Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "", "shareId", "", "shareCode", "", "shareStatus", "", "shareStatusText", "expireTime", "expireTimemillis", "updateTimemillis", "downloadTotalCount", "coverUrl", "resourceUrl", "deviceType", "deviceModel", "createTimemillis", "wfType", "dialName", "userName", ServiceNodeBundleKeys.DEVICE_NAME, "templateId", "versionId", "<init>", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getShareId", "()J", "getShareCode", "()Ljava/lang/String;", "getShareStatus", "()I", "getShareStatusText", "getExpireTime", "getExpireTimemillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUpdateTimemillis", "getDownloadTotalCount", "getCoverUrl", "getResourceUrl", "getDeviceType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDeviceModel", "getCreateTimemillis", "getWfType", "getDialName", "getUserName", "getDeviceName", "getTemplateId", "getVersionId", "status", "getStatus", "thumbnailUrl", "getThumbnailUrl", "claimedCount", "getClaimedCount", "expireTimeMillis", "getExpireTimeMillis", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeResp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeResp.kt\ncom/heytap/health/watchface/network/bean/ShareCodeDto\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: classes2.dex */
public final /* data */ class ShareCodeDto {
    public static final int $stable = 0;

    @Nullable
    private final String coverUrl;

    @Nullable
    private final Long createTimemillis;

    @Nullable
    private final String deviceModel;

    @Nullable
    private final String deviceName;

    @Nullable
    private final Integer deviceType;

    @Nullable
    private final String dialName;
    private final int downloadTotalCount;

    @Nullable
    private final String expireTime;

    @Nullable
    private final Long expireTimemillis;

    @Nullable
    private final String resourceUrl;

    @Nullable
    private final String shareCode;
    private final long shareId;
    private final int shareStatus;

    @Nullable
    private final String shareStatusText;

    @Nullable
    private final String templateId;

    @Nullable
    private final Long updateTimemillis;

    @Nullable
    private final String userName;

    @Nullable
    private final Long versionId;

    @Nullable
    private final Integer wfType;

    public ShareCodeDto() {
        this(0L, null, 0, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public static /* synthetic */ ShareCodeDto copy$default(ShareCodeDto shareCodeDto, long j, String str, int i, String str2, String str3, Long l, Long l2, int i2, String str4, String str5, Integer num, String str6, Long l3, Integer num2, String str7, String str8, String str9, String str10, Long l4, int i3, Object obj) {
        Long l5;
        String str11;
        long j2 = (i3 & 1) != 0 ? shareCodeDto.shareId : j;
        String str12 = (i3 & 2) != 0 ? shareCodeDto.shareCode : str;
        int i4 = (i3 & 4) != 0 ? shareCodeDto.shareStatus : i;
        String str13 = (i3 & 8) != 0 ? shareCodeDto.shareStatusText : str2;
        String str14 = (i3 & 16) != 0 ? shareCodeDto.expireTime : str3;
        Long l6 = (i3 & 32) != 0 ? shareCodeDto.expireTimemillis : l;
        Long l7 = (i3 & 64) != 0 ? shareCodeDto.updateTimemillis : l2;
        int i5 = (i3 & 128) != 0 ? shareCodeDto.downloadTotalCount : i2;
        String str15 = (i3 & 256) != 0 ? shareCodeDto.coverUrl : str4;
        String str16 = (i3 & 512) != 0 ? shareCodeDto.resourceUrl : str5;
        Integer num3 = (i3 & 1024) != 0 ? shareCodeDto.deviceType : num;
        String str17 = (i3 & 2048) != 0 ? shareCodeDto.deviceModel : str6;
        Long l8 = (i3 & 4096) != 0 ? shareCodeDto.createTimemillis : l3;
        long j3 = j2;
        Integer num4 = (i3 & 8192) != 0 ? shareCodeDto.wfType : num2;
        String str18 = (i3 & 16384) != 0 ? shareCodeDto.dialName : str7;
        String str19 = (i3 & 32768) != 0 ? shareCodeDto.userName : str8;
        String str20 = (i3 & 65536) != 0 ? shareCodeDto.deviceName : str9;
        String str21 = (i3 & 131072) != 0 ? shareCodeDto.templateId : str10;
        if ((i3 & 262144) != 0) {
            str11 = str21;
            l5 = shareCodeDto.versionId;
        } else {
            l5 = l4;
            str11 = str21;
        }
        return shareCodeDto.copy(j3, str12, i4, str13, str14, l6, l7, i5, str15, str16, num3, str17, l8, num4, str18, str19, str20, str11, l5);
    }

    /* renamed from: component1, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Long getCreateTimemillis() {
        return this.createTimemillis;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Integer getWfType() {
        return this.wfType;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final String getDialName() {
        return this.dialName;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Long getVersionId() {
        return this.versionId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    /* renamed from: component3, reason: from getter */
    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getShareStatusText() {
        return this.shareStatusText;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getExpireTime() {
        return this.expireTime;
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

    /* renamed from: component8, reason: from getter */
    public final int getDownloadTotalCount() {
        return this.downloadTotalCount;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @NotNull
    public final ShareCodeDto copy(long shareId, @Nullable String shareCode, int shareStatus, @Nullable String shareStatusText, @Nullable String expireTime, @Nullable Long expireTimemillis, @Nullable Long updateTimemillis, int downloadTotalCount, @Nullable String coverUrl, @Nullable String resourceUrl, @Nullable Integer deviceType, @Nullable String deviceModel, @Nullable Long createTimemillis, @Nullable Integer wfType, @Nullable String dialName, @Nullable String userName, @Nullable String deviceName, @Nullable String templateId, @Nullable Long versionId) {
        return new ShareCodeDto(shareId, shareCode, shareStatus, shareStatusText, expireTime, expireTimemillis, updateTimemillis, downloadTotalCount, coverUrl, resourceUrl, deviceType, deviceModel, createTimemillis, wfType, dialName, userName, deviceName, templateId, versionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareCodeDto)) {
            return false;
        }
        ShareCodeDto shareCodeDto = (ShareCodeDto) other;
        return this.shareId == shareCodeDto.shareId && Intrinsics.areEqual(this.shareCode, shareCodeDto.shareCode) && this.shareStatus == shareCodeDto.shareStatus && Intrinsics.areEqual(this.shareStatusText, shareCodeDto.shareStatusText) && Intrinsics.areEqual(this.expireTime, shareCodeDto.expireTime) && Intrinsics.areEqual(this.expireTimemillis, shareCodeDto.expireTimemillis) && Intrinsics.areEqual(this.updateTimemillis, shareCodeDto.updateTimemillis) && this.downloadTotalCount == shareCodeDto.downloadTotalCount && Intrinsics.areEqual(this.coverUrl, shareCodeDto.coverUrl) && Intrinsics.areEqual(this.resourceUrl, shareCodeDto.resourceUrl) && Intrinsics.areEqual(this.deviceType, shareCodeDto.deviceType) && Intrinsics.areEqual(this.deviceModel, shareCodeDto.deviceModel) && Intrinsics.areEqual(this.createTimemillis, shareCodeDto.createTimemillis) && Intrinsics.areEqual(this.wfType, shareCodeDto.wfType) && Intrinsics.areEqual(this.dialName, shareCodeDto.dialName) && Intrinsics.areEqual(this.userName, shareCodeDto.userName) && Intrinsics.areEqual(this.deviceName, shareCodeDto.deviceName) && Intrinsics.areEqual(this.templateId, shareCodeDto.templateId) && Intrinsics.areEqual(this.versionId, shareCodeDto.versionId);
    }

    public final int getClaimedCount() {
        return this.downloadTotalCount;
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
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getDialName() {
        return this.dialName;
    }

    public final int getDownloadTotalCount() {
        return this.downloadTotalCount;
    }

    @Nullable
    public final String getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    public final Long getExpireTimeMillis() {
        Long l = this.expireTimemillis;
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                return l;
            }
        }
        return xci.a.a(this.expireTime);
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

    public final long getShareId() {
        return this.shareId;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    public final String getShareStatusText() {
        return this.shareStatusText;
    }

    public final int getStatus() {
        return this.shareStatus;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final String getThumbnailUrl() {
        return this.coverUrl;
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
        int iHashCode = Long.hashCode(this.shareId) * 31;
        String str = this.shareCode;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.shareStatus)) * 31;
        String str2 = this.shareStatusText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expireTime;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.expireTimemillis;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.updateTimemillis;
        int iHashCode6 = (((iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31) + Integer.hashCode(this.downloadTotalCount)) * 31;
        String str4 = this.coverUrl;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.resourceUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.deviceType;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.deviceModel;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l3 = this.createTimemillis;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num2 = this.wfType;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str7 = this.dialName;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.userName;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceName;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.templateId;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l4 = this.versionId;
        return iHashCode16 + (l4 != null ? l4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShareCodeDto(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", shareStatus=" + this.shareStatus + ", shareStatusText=" + this.shareStatusText + ", expireTime=" + this.expireTime + ", expireTimemillis=" + this.expireTimemillis + ", updateTimemillis=" + this.updateTimemillis + ", downloadTotalCount=" + this.downloadTotalCount + ", coverUrl=" + this.coverUrl + ", resourceUrl=" + this.resourceUrl + ", deviceType=" + this.deviceType + ", deviceModel=" + this.deviceModel + ", createTimemillis=" + this.createTimemillis + ", wfType=" + this.wfType + ", dialName=" + this.dialName + ", userName=" + this.userName + ", deviceName=" + this.deviceName + ", templateId=" + this.templateId + ", versionId=" + this.versionId + ")";
    }

    public ShareCodeDto(long j, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable Long l, @Nullable Long l2, int i2, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable String str6, @Nullable Long l3, @Nullable Integer num2, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable Long l4) {
        this.shareId = j;
        this.shareCode = str;
        this.shareStatus = i;
        this.shareStatusText = str2;
        this.expireTime = str3;
        this.expireTimemillis = l;
        this.updateTimemillis = l2;
        this.downloadTotalCount = i2;
        this.coverUrl = str4;
        this.resourceUrl = str5;
        this.deviceType = num;
        this.deviceModel = str6;
        this.createTimemillis = l3;
        this.wfType = num2;
        this.dialName = str7;
        this.userName = str8;
        this.deviceName = str9;
        this.templateId = str10;
        this.versionId = l4;
    }

    public /* synthetic */ ShareCodeDto(long j, String str, int i, String str2, String str3, Long l, Long l2, int i2, String str4, String str5, Integer num, String str6, Long l3, Integer num2, String str7, String str8, String str9, String str10, Long l4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : l, (i3 & 64) != 0 ? null : l2, (i3 & 128) == 0 ? i2 : 0, (i3 & 256) != 0 ? null : str4, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? null : num, (i3 & 2048) != 0 ? null : str6, (i3 & 4096) != 0 ? null : l3, (i3 & 8192) != 0 ? null : num2, (i3 & 16384) != 0 ? null : str7, (32768 & i3) != 0 ? null : str8, (i3 & 65536) != 0 ? null : str9, (i3 & 131072) != 0 ? null : str10, (i3 & 262144) != 0 ? null : l4);
    }
}
