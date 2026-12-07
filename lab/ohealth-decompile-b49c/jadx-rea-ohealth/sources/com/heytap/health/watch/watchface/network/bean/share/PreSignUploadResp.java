package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0082\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001f\u0010\u0016¨\u00061"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/PreSignUploadResp;", "", "preUploadId", "", "uploadUrl", "ocsUrl", "shareId", "", "shareCode", "clientFileId", "fileKey", "cloudFileName", "bizType", "", "expireIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "getPreUploadId", "()Ljava/lang/String;", "getUploadUrl", "getOcsUrl", "getShareId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getShareCode", "getClientFileId", "getFileKey", "getCloudFileName", "getBizType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExpireIn", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)Lcom/heytap/health/watch/watchface/network/bean/share/PreSignUploadResp;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class PreSignUploadResp {
    public static final int $stable = 0;

    @Nullable
    private final Integer bizType;

    @Nullable
    private final String clientFileId;

    @Nullable
    private final String cloudFileName;

    @Nullable
    private final Long expireIn;

    @Nullable
    private final String fileKey;

    @Nullable
    private final String ocsUrl;

    @NotNull
    private final String preUploadId;

    @NotNull
    private final String shareCode;

    @Nullable
    private final Long shareId;

    @Nullable
    private final String uploadUrl;

    public PreSignUploadResp() {
        this(null, null, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public static /* synthetic */ PreSignUploadResp copy$default(PreSignUploadResp preSignUploadResp, String str, String str2, String str3, Long l, String str4, String str5, String str6, String str7, Integer num, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preSignUploadResp.preUploadId;
        }
        if ((i & 2) != 0) {
            str2 = preSignUploadResp.uploadUrl;
        }
        if ((i & 4) != 0) {
            str3 = preSignUploadResp.ocsUrl;
        }
        if ((i & 8) != 0) {
            l = preSignUploadResp.shareId;
        }
        if ((i & 16) != 0) {
            str4 = preSignUploadResp.shareCode;
        }
        if ((i & 32) != 0) {
            str5 = preSignUploadResp.clientFileId;
        }
        if ((i & 64) != 0) {
            str6 = preSignUploadResp.fileKey;
        }
        if ((i & 128) != 0) {
            str7 = preSignUploadResp.cloudFileName;
        }
        if ((i & 256) != 0) {
            num = preSignUploadResp.bizType;
        }
        if ((i & 512) != 0) {
            l2 = preSignUploadResp.expireIn;
        }
        Integer num2 = num;
        Long l3 = l2;
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return preSignUploadResp.copy(str, str2, str3, l, str10, str11, str8, str9, num2, l3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getPreUploadId() {
        return this.preUploadId;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final Long getExpireIn() {
        return this.expireIn;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getOcsUrl() {
        return this.ocsUrl;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Long getShareId() {
        return this.shareId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getFileKey() {
        return this.fileKey;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getCloudFileName() {
        return this.cloudFileName;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final Integer getBizType() {
        return this.bizType;
    }

    @NotNull
    public final PreSignUploadResp copy(@NotNull String preUploadId, @Nullable String uploadUrl, @Nullable String ocsUrl, @Nullable Long shareId, @NotNull String shareCode, @Nullable String clientFileId, @Nullable String fileKey, @Nullable String cloudFileName, @Nullable Integer bizType, @Nullable Long expireIn) {
        Intrinsics.checkNotNullParameter(preUploadId, "preUploadId");
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        return new PreSignUploadResp(preUploadId, uploadUrl, ocsUrl, shareId, shareCode, clientFileId, fileKey, cloudFileName, bizType, expireIn);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreSignUploadResp)) {
            return false;
        }
        PreSignUploadResp preSignUploadResp = (PreSignUploadResp) other;
        return Intrinsics.areEqual(this.preUploadId, preSignUploadResp.preUploadId) && Intrinsics.areEqual(this.uploadUrl, preSignUploadResp.uploadUrl) && Intrinsics.areEqual(this.ocsUrl, preSignUploadResp.ocsUrl) && Intrinsics.areEqual(this.shareId, preSignUploadResp.shareId) && Intrinsics.areEqual(this.shareCode, preSignUploadResp.shareCode) && Intrinsics.areEqual(this.clientFileId, preSignUploadResp.clientFileId) && Intrinsics.areEqual(this.fileKey, preSignUploadResp.fileKey) && Intrinsics.areEqual(this.cloudFileName, preSignUploadResp.cloudFileName) && Intrinsics.areEqual(this.bizType, preSignUploadResp.bizType) && Intrinsics.areEqual(this.expireIn, preSignUploadResp.expireIn);
    }

    @Nullable
    public final Integer getBizType() {
        return this.bizType;
    }

    @Nullable
    public final String getClientFileId() {
        return this.clientFileId;
    }

    @Nullable
    public final String getCloudFileName() {
        return this.cloudFileName;
    }

    @Nullable
    public final Long getExpireIn() {
        return this.expireIn;
    }

    @Nullable
    public final String getFileKey() {
        return this.fileKey;
    }

    @Nullable
    public final String getOcsUrl() {
        return this.ocsUrl;
    }

    @NotNull
    public final String getPreUploadId() {
        return this.preUploadId;
    }

    @NotNull
    public final String getShareCode() {
        return this.shareCode;
    }

    @Nullable
    public final Long getShareId() {
        return this.shareId;
    }

    @Nullable
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public int hashCode() {
        int iHashCode = this.preUploadId.hashCode() * 31;
        String str = this.uploadUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ocsUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.shareId;
        int iHashCode4 = (((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31) + this.shareCode.hashCode()) * 31;
        String str3 = this.clientFileId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fileKey;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cloudFileName;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.bizType;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.expireIn;
        return iHashCode8 + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PreSignUploadResp(preUploadId=" + this.preUploadId + ", uploadUrl=" + this.uploadUrl + ", ocsUrl=" + this.ocsUrl + ", shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", clientFileId=" + this.clientFileId + ", fileKey=" + this.fileKey + ", cloudFileName=" + this.cloudFileName + ", bizType=" + this.bizType + ", expireIn=" + this.expireIn + ")";
    }

    public PreSignUploadResp(@NotNull String preUploadId, @Nullable String str, @Nullable String str2, @Nullable Long l, @NotNull String shareCode, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable Long l2) {
        Intrinsics.checkNotNullParameter(preUploadId, "preUploadId");
        Intrinsics.checkNotNullParameter(shareCode, "shareCode");
        this.preUploadId = preUploadId;
        this.uploadUrl = str;
        this.ocsUrl = str2;
        this.shareId = l;
        this.shareCode = shareCode;
        this.clientFileId = str3;
        this.fileKey = str4;
        this.cloudFileName = str5;
        this.bizType = num;
        this.expireIn = l2;
    }

    public /* synthetic */ PreSignUploadResp(String str, String str2, String str3, Long l, String str4, String str5, String str6, String str7, Integer num, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : l, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : l2);
    }
}
