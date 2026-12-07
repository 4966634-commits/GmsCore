package com.heytap.health.watch.watchface.business.mine.sharecode.card;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b6\b\u0087\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0016HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÐ\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010GJ\u0013\u0010H\u001a\u00020\u00162\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010J\u001a\u00020\u0007HÖ\u0001J\t\u0010K\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0011\u00102\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b2\u00100R\u0011\u00103\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b3\u00100¨\u0006L"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "", "shareId", "", "shareCode", "", "shareStatus", "", "contentHash", "templateId", "packageName", "deviceMac", "shareDays", "createTimemillis", "updateTimemillis", "expireTimeMillis", "coverUrl", "localPreviewPath", "createdAt", "uploadStartedAt", "viewedVersion", "backDialogShown", "", "accountKey", "<init>", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;JJJZLjava/lang/String;)V", "getShareId", "()J", "getShareCode", "()Ljava/lang/String;", "getShareStatus", "()I", "getContentHash", "getTemplateId", "getPackageName", "getDeviceMac", "getShareDays", "getCreateTimemillis", "getUpdateTimemillis", "getExpireTimeMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCoverUrl", "getLocalPreviewPath", "getCreatedAt", "getUploadStartedAt", "getViewedVersion", "getBackDialogShown", "()Z", "getAccountKey", "isExpired", "isUnviewedCompleted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;JJJZLjava/lang/String;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/LocalShareTask;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class LocalShareTask {
    public static final int $stable = 0;

    @Nullable
    private final String accountKey;
    private final boolean backDialogShown;

    @NotNull
    private final String contentHash;

    @Nullable
    private final String coverUrl;
    private final long createTimemillis;
    private final long createdAt;

    @Nullable
    private final String deviceMac;

    @Nullable
    private final Long expireTimeMillis;

    @Nullable
    private final String localPreviewPath;

    @NotNull
    private final String packageName;

    @Nullable
    private final String shareCode;
    private final int shareDays;
    private final long shareId;
    private final int shareStatus;

    @Nullable
    private final String templateId;
    private final long updateTimemillis;
    private final long uploadStartedAt;
    private final long viewedVersion;

    public LocalShareTask(long j, @Nullable String str, int i, @NotNull String contentHash, @Nullable String str2, @NotNull String packageName, @Nullable String str3, int i2, long j2, long j3, @Nullable Long l, @Nullable String str4, @Nullable String str5, long j4, long j5, long j6, boolean z, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.shareId = j;
        this.shareCode = str;
        this.shareStatus = i;
        this.contentHash = contentHash;
        this.templateId = str2;
        this.packageName = packageName;
        this.deviceMac = str3;
        this.shareDays = i2;
        this.createTimemillis = j2;
        this.updateTimemillis = j3;
        this.expireTimeMillis = l;
        this.coverUrl = str4;
        this.localPreviewPath = str5;
        this.createdAt = j4;
        this.uploadStartedAt = j5;
        this.viewedVersion = j6;
        this.backDialogShown = z;
        this.accountKey = str6;
    }

    public static /* synthetic */ LocalShareTask copy$default(LocalShareTask localShareTask, long j, String str, int i, String str2, String str3, String str4, String str5, int i2, long j2, long j3, Long l, String str6, String str7, long j4, long j5, long j6, boolean z, String str8, int i3, Object obj) {
        String str9;
        long j7;
        long j8 = (i3 & 1) != 0 ? localShareTask.shareId : j;
        String str10 = (i3 & 2) != 0 ? localShareTask.shareCode : str;
        int i4 = (i3 & 4) != 0 ? localShareTask.shareStatus : i;
        String str11 = (i3 & 8) != 0 ? localShareTask.contentHash : str2;
        String str12 = (i3 & 16) != 0 ? localShareTask.templateId : str3;
        String str13 = (i3 & 32) != 0 ? localShareTask.packageName : str4;
        String str14 = (i3 & 64) != 0 ? localShareTask.deviceMac : str5;
        int i5 = (i3 & 128) != 0 ? localShareTask.shareDays : i2;
        long j9 = (i3 & 256) != 0 ? localShareTask.createTimemillis : j2;
        long j10 = (i3 & 512) != 0 ? localShareTask.updateTimemillis : j3;
        Long l2 = (i3 & 1024) != 0 ? localShareTask.expireTimeMillis : l;
        long j11 = j8;
        String str15 = (i3 & 2048) != 0 ? localShareTask.coverUrl : str6;
        String str16 = (i3 & 4096) != 0 ? localShareTask.localPreviewPath : str7;
        long j12 = (i3 & 8192) != 0 ? localShareTask.createdAt : j4;
        long j13 = (i3 & 16384) != 0 ? localShareTask.uploadStartedAt : j5;
        long j14 = (i3 & 32768) != 0 ? localShareTask.viewedVersion : j6;
        boolean z2 = (i3 & 65536) != 0 ? localShareTask.backDialogShown : z;
        if ((i3 & 131072) != 0) {
            j7 = j14;
            str9 = localShareTask.accountKey;
        } else {
            str9 = str8;
            j7 = j14;
        }
        return localShareTask.copy(j11, str10, i4, str11, str12, str13, str14, i5, j9, j10, l2, str15, str16, j12, j13, j7, z2, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    /* renamed from: component10, reason: from getter */
    public final long getUpdateTimemillis() {
        return this.updateTimemillis;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final Long getExpireTimeMillis() {
        return this.expireTimeMillis;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getLocalPreviewPath() {
        return this.localPreviewPath;
    }

    /* renamed from: component14, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component15, reason: from getter */
    public final long getUploadStartedAt() {
        return this.uploadStartedAt;
    }

    /* renamed from: component16, reason: from getter */
    public final long getViewedVersion() {
        return this.viewedVersion;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getBackDialogShown() {
        return this.backDialogShown;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final String getAccountKey() {
        return this.accountKey;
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

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getContentHash() {
        return this.contentHash;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    /* renamed from: component8, reason: from getter */
    public final int getShareDays() {
        return this.shareDays;
    }

    /* renamed from: component9, reason: from getter */
    public final long getCreateTimemillis() {
        return this.createTimemillis;
    }

    @NotNull
    public final LocalShareTask copy(long shareId, @Nullable String shareCode, int shareStatus, @NotNull String contentHash, @Nullable String templateId, @NotNull String packageName, @Nullable String deviceMac, int shareDays, long createTimemillis, long updateTimemillis, @Nullable Long expireTimeMillis, @Nullable String coverUrl, @Nullable String localPreviewPath, long createdAt, long uploadStartedAt, long viewedVersion, boolean backDialogShown, @Nullable String accountKey) {
        Intrinsics.checkNotNullParameter(contentHash, "contentHash");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return new LocalShareTask(shareId, shareCode, shareStatus, contentHash, templateId, packageName, deviceMac, shareDays, createTimemillis, updateTimemillis, expireTimeMillis, coverUrl, localPreviewPath, createdAt, uploadStartedAt, viewedVersion, backDialogShown, accountKey);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalShareTask)) {
            return false;
        }
        LocalShareTask localShareTask = (LocalShareTask) other;
        return this.shareId == localShareTask.shareId && Intrinsics.areEqual(this.shareCode, localShareTask.shareCode) && this.shareStatus == localShareTask.shareStatus && Intrinsics.areEqual(this.contentHash, localShareTask.contentHash) && Intrinsics.areEqual(this.templateId, localShareTask.templateId) && Intrinsics.areEqual(this.packageName, localShareTask.packageName) && Intrinsics.areEqual(this.deviceMac, localShareTask.deviceMac) && this.shareDays == localShareTask.shareDays && this.createTimemillis == localShareTask.createTimemillis && this.updateTimemillis == localShareTask.updateTimemillis && Intrinsics.areEqual(this.expireTimeMillis, localShareTask.expireTimeMillis) && Intrinsics.areEqual(this.coverUrl, localShareTask.coverUrl) && Intrinsics.areEqual(this.localPreviewPath, localShareTask.localPreviewPath) && this.createdAt == localShareTask.createdAt && this.uploadStartedAt == localShareTask.uploadStartedAt && this.viewedVersion == localShareTask.viewedVersion && this.backDialogShown == localShareTask.backDialogShown && Intrinsics.areEqual(this.accountKey, localShareTask.accountKey);
    }

    @Nullable
    public final String getAccountKey() {
        return this.accountKey;
    }

    public final boolean getBackDialogShown() {
        return this.backDialogShown;
    }

    @NotNull
    public final String getContentHash() {
        return this.contentHash;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getCreateTimemillis() {
        return this.createTimemillis;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    public final Long getExpireTimeMillis() {
        return this.expireTimeMillis;
    }

    @Nullable
    public final String getLocalPreviewPath() {
        return this.localPreviewPath;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    public final String getShareCode() {
        return this.shareCode;
    }

    public final int getShareDays() {
        return this.shareDays;
    }

    public final long getShareId() {
        return this.shareId;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    public final long getUpdateTimemillis() {
        return this.updateTimemillis;
    }

    public final long getUploadStartedAt() {
        return this.uploadStartedAt;
    }

    public final long getViewedVersion() {
        return this.viewedVersion;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.shareId) * 31;
        String str = this.shareCode;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.shareStatus)) * 31) + this.contentHash.hashCode()) * 31;
        String str2 = this.templateId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.packageName.hashCode()) * 31;
        String str3 = this.deviceMac;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.shareDays)) * 31) + Long.hashCode(this.createTimemillis)) * 31) + Long.hashCode(this.updateTimemillis)) * 31;
        Long l = this.expireTimeMillis;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.coverUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.localPreviewPath;
        int iHashCode7 = (((((((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.uploadStartedAt)) * 31) + Long.hashCode(this.viewedVersion)) * 31) + Boolean.hashCode(this.backDialogShown)) * 31;
        String str6 = this.accountKey;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isExpired() {
        Long l = this.expireTimeMillis;
        return l != null && l.longValue() > 0 && System.currentTimeMillis() >= this.expireTimeMillis.longValue();
    }

    public final boolean isUnviewedCompleted() {
        return SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 4}).contains(Integer.valueOf(this.shareStatus)) && !isExpired() && this.viewedVersion < this.updateTimemillis;
    }

    @NotNull
    public String toString() {
        return "LocalShareTask(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", shareStatus=" + this.shareStatus + ", contentHash=" + this.contentHash + ", templateId=" + this.templateId + ", packageName=" + this.packageName + ", deviceMac=" + this.deviceMac + ", shareDays=" + this.shareDays + ", createTimemillis=" + this.createTimemillis + ", updateTimemillis=" + this.updateTimemillis + ", expireTimeMillis=" + this.expireTimeMillis + ", coverUrl=" + this.coverUrl + ", localPreviewPath=" + this.localPreviewPath + ", createdAt=" + this.createdAt + ", uploadStartedAt=" + this.uploadStartedAt + ", viewedVersion=" + this.viewedVersion + ", backDialogShown=" + this.backDialogShown + ", accountKey=" + this.accountKey + ")";
    }

    public /* synthetic */ LocalShareTask(long j, String str, int i, String str2, String str3, String str4, String str5, int i2, long j2, long j3, Long l, String str6, String str7, long j4, long j5, long j6, boolean z, String str8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, i, str2, str3, str4, str5, i2, j2, j3, l, str6, str7, j4, j5, (i3 & 32768) != 0 ? 0L : j6, (i3 & 65536) != 0 ? false : z, (i3 & 131072) != 0 ? null : str8);
    }
}
