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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010/\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJª\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\nHÖ\u0001J\t\u00109\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b!\u0010\u0015R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\"\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b#\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b%\u0010\u001d¨\u0006:"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "", "appId", "", "coverPreUploadId", "", "deviceModel", ServiceNodeBundleKeys.DEVICE_NAME, "dialName", "shareDays", "", "shareId", "userName", "versionId", "wfType", "sourceShareId", "templateId", "deviceType", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;)V", "getAppId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCoverPreUploadId", "()Ljava/lang/String;", "getDeviceModel", "getDeviceName", "getDialName", "getShareDays", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShareId", "getUserName", "getVersionId", "getWfType", "getSourceShareId", "getTemplateId", "getDeviceType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;)Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateReq;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ShareCreateReq {
    public static final int $stable = 0;

    @Nullable
    private final Long appId;

    @Nullable
    private final String coverPreUploadId;

    @Nullable
    private final String deviceModel;

    @Nullable
    private final String deviceName;

    @Nullable
    private final Integer deviceType;

    @Nullable
    private final String dialName;

    @Nullable
    private final Integer shareDays;

    @Nullable
    private final Long shareId;

    @Nullable
    private final Long sourceShareId;

    @Nullable
    private final String templateId;

    @Nullable
    private final String userName;

    @Nullable
    private final Long versionId;

    @Nullable
    private final Integer wfType;

    public ShareCreateReq() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ ShareCreateReq copy$default(ShareCreateReq shareCreateReq, Long l, String str, String str2, String str3, String str4, Integer num, Long l2, String str5, Long l3, Integer num2, Long l4, String str6, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = shareCreateReq.appId;
        }
        return shareCreateReq.copy(l, (i & 2) != 0 ? shareCreateReq.coverPreUploadId : str, (i & 4) != 0 ? shareCreateReq.deviceModel : str2, (i & 8) != 0 ? shareCreateReq.deviceName : str3, (i & 16) != 0 ? shareCreateReq.dialName : str4, (i & 32) != 0 ? shareCreateReq.shareDays : num, (i & 64) != 0 ? shareCreateReq.shareId : l2, (i & 128) != 0 ? shareCreateReq.userName : str5, (i & 256) != 0 ? shareCreateReq.versionId : l3, (i & 512) != 0 ? shareCreateReq.wfType : num2, (i & 1024) != 0 ? shareCreateReq.sourceShareId : l4, (i & 2048) != 0 ? shareCreateReq.templateId : str6, (i & 4096) != 0 ? shareCreateReq.deviceType : num3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Long getAppId() {
        return this.appId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Integer getWfType() {
        return this.wfType;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Long getSourceShareId() {
        return this.sourceShareId;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Integer getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getCoverPreUploadId() {
        return this.coverPreUploadId;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getDialName() {
        return this.dialName;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Integer getShareDays() {
        return this.shareDays;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Long getShareId() {
        return this.shareId;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Long getVersionId() {
        return this.versionId;
    }

    @NotNull
    public final ShareCreateReq copy(@Nullable Long appId, @Nullable String coverPreUploadId, @Nullable String deviceModel, @Nullable String deviceName, @Nullable String dialName, @Nullable Integer shareDays, @Nullable Long shareId, @Nullable String userName, @Nullable Long versionId, @Nullable Integer wfType, @Nullable Long sourceShareId, @Nullable String templateId, @Nullable Integer deviceType) {
        return new ShareCreateReq(appId, coverPreUploadId, deviceModel, deviceName, dialName, shareDays, shareId, userName, versionId, wfType, sourceShareId, templateId, deviceType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareCreateReq)) {
            return false;
        }
        ShareCreateReq shareCreateReq = (ShareCreateReq) other;
        return Intrinsics.areEqual(this.appId, shareCreateReq.appId) && Intrinsics.areEqual(this.coverPreUploadId, shareCreateReq.coverPreUploadId) && Intrinsics.areEqual(this.deviceModel, shareCreateReq.deviceModel) && Intrinsics.areEqual(this.deviceName, shareCreateReq.deviceName) && Intrinsics.areEqual(this.dialName, shareCreateReq.dialName) && Intrinsics.areEqual(this.shareDays, shareCreateReq.shareDays) && Intrinsics.areEqual(this.shareId, shareCreateReq.shareId) && Intrinsics.areEqual(this.userName, shareCreateReq.userName) && Intrinsics.areEqual(this.versionId, shareCreateReq.versionId) && Intrinsics.areEqual(this.wfType, shareCreateReq.wfType) && Intrinsics.areEqual(this.sourceShareId, shareCreateReq.sourceShareId) && Intrinsics.areEqual(this.templateId, shareCreateReq.templateId) && Intrinsics.areEqual(this.deviceType, shareCreateReq.deviceType);
    }

    @Nullable
    public final Long getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getCoverPreUploadId() {
        return this.coverPreUploadId;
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

    @Nullable
    public final Integer getShareDays() {
        return this.shareDays;
    }

    @Nullable
    public final Long getShareId() {
        return this.shareId;
    }

    @Nullable
    public final Long getSourceShareId() {
        return this.sourceShareId;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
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
        Long l = this.appId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.coverPreUploadId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deviceModel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dialName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.shareDays;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.shareId;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str5 = this.userName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l3 = this.versionId;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num2 = this.wfType;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l4 = this.sourceShareId;
        int iHashCode11 = (iHashCode10 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str6 = this.templateId;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num3 = this.deviceType;
        return iHashCode12 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShareCreateReq(appId=" + this.appId + ", coverPreUploadId=" + this.coverPreUploadId + ", deviceModel=" + this.deviceModel + ", deviceName=" + this.deviceName + ", dialName=" + this.dialName + ", shareDays=" + this.shareDays + ", shareId=" + this.shareId + ", userName=" + this.userName + ", versionId=" + this.versionId + ", wfType=" + this.wfType + ", sourceShareId=" + this.sourceShareId + ", templateId=" + this.templateId + ", deviceType=" + this.deviceType + ")";
    }

    public ShareCreateReq(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Long l2, @Nullable String str5, @Nullable Long l3, @Nullable Integer num2, @Nullable Long l4, @Nullable String str6, @Nullable Integer num3) {
        this.appId = l;
        this.coverPreUploadId = str;
        this.deviceModel = str2;
        this.deviceName = str3;
        this.dialName = str4;
        this.shareDays = num;
        this.shareId = l2;
        this.userName = str5;
        this.versionId = l3;
        this.wfType = num2;
        this.sourceShareId = l4;
        this.templateId = str6;
        this.deviceType = num3;
    }

    public /* synthetic */ ShareCreateReq(Long l, String str, String str2, String str3, String str4, Integer num, Long l2, String str5, Long l3, Integer num2, Long l4, String str6, Integer num3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : l2, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : l3, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : l4, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : num3);
    }
}
