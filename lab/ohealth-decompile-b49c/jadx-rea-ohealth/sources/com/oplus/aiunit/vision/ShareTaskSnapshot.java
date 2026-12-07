package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskFailure;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b.\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b$\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b2\u0010#R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b+\u00101R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b0\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b \u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010)\u001a\u0004\b3\u0010\u001aR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b;\u0010)\u001a\u0004\b:\u0010\u001aR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b(\u0010\u001a¨\u0006="}, d2 = {"Lcom/oplus/aiunit/vision/afi;", "", "", "shareId", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "stage", "", "shareCode", "", "shareStatus", "previewPath", "coverUrl", "uploadStartedAt", "updateTimemillis", "expireTimeMillis", "", "viewed", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "failure", "backDialogShown", "templateId", "wfName", "deviceMac", "<init>", "(JLcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/Long;ZLcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "g", "()J", "b", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskStage;", "c", "Ljava/lang/String;", "f", "d", "I", "getShareStatus", "e", "Ljava/lang/Long;", "k", "()Ljava/lang/Long;", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", CmcdData.STREAM_TYPE_LIVE, "()Z", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", "getFailure", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/card/ShareTaskFailure;", CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.afi, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ShareTaskSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long shareId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShareTaskStage stage;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String shareCode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int shareStatus;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String previewPath;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String coverUrl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long uploadStartedAt;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long updateTimemillis;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long expireTimeMillis;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean viewed;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final ShareTaskFailure failure;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean backDialogShown;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String templateId;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final String wfName;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final String deviceMac;

    public ShareTaskSnapshot(long j, @NotNull ShareTaskStage stage, @Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable Long l, long j2, @Nullable Long l2, boolean z, @Nullable ShareTaskFailure shareTaskFailure, boolean z2, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.shareId = j;
        this.stage = stage;
        this.shareCode = str;
        this.shareStatus = i;
        this.previewPath = str2;
        this.coverUrl = str3;
        this.uploadStartedAt = l;
        this.updateTimemillis = j2;
        this.expireTimeMillis = l2;
        this.viewed = z;
        this.failure = shareTaskFailure;
        this.backDialogShown = z2;
        this.templateId = str4;
        this.wfName = str5;
        this.deviceMac = str6;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBackDialogShown() {
        return this.backDialogShown;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Long getExpireTimeMillis() {
        return this.expireTimeMillis;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getPreviewPath() {
        return this.previewPath;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareTaskSnapshot)) {
            return false;
        }
        ShareTaskSnapshot shareTaskSnapshot = (ShareTaskSnapshot) other;
        return this.shareId == shareTaskSnapshot.shareId && this.stage == shareTaskSnapshot.stage && Intrinsics.areEqual(this.shareCode, shareTaskSnapshot.shareCode) && this.shareStatus == shareTaskSnapshot.shareStatus && Intrinsics.areEqual(this.previewPath, shareTaskSnapshot.previewPath) && Intrinsics.areEqual(this.coverUrl, shareTaskSnapshot.coverUrl) && Intrinsics.areEqual(this.uploadStartedAt, shareTaskSnapshot.uploadStartedAt) && this.updateTimemillis == shareTaskSnapshot.updateTimemillis && Intrinsics.areEqual(this.expireTimeMillis, shareTaskSnapshot.expireTimeMillis) && this.viewed == shareTaskSnapshot.viewed && this.failure == shareTaskSnapshot.failure && this.backDialogShown == shareTaskSnapshot.backDialogShown && Intrinsics.areEqual(this.templateId, shareTaskSnapshot.templateId) && Intrinsics.areEqual(this.wfName, shareTaskSnapshot.wfName) && Intrinsics.areEqual(this.deviceMac, shareTaskSnapshot.deviceMac);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final String getShareCode() {
        return this.shareCode;
    }

    /* renamed from: g, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ShareTaskStage getStage() {
        return this.stage;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.shareId) * 31) + this.stage.hashCode()) * 31;
        String str = this.shareCode;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.shareStatus)) * 31;
        String str2 = this.previewPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.uploadStartedAt;
        int iHashCode5 = (((iHashCode4 + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.updateTimemillis)) * 31;
        Long l2 = this.expireTimeMillis;
        int iHashCode6 = (((iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31) + Boolean.hashCode(this.viewed)) * 31;
        ShareTaskFailure shareTaskFailure = this.failure;
        int iHashCode7 = (((iHashCode6 + (shareTaskFailure == null ? 0 : shareTaskFailure.hashCode())) * 31) + Boolean.hashCode(this.backDialogShown)) * 31;
        String str4 = this.templateId;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.wfName;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceMac;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    /* renamed from: j, reason: from getter */
    public final long getUpdateTimemillis() {
        return this.updateTimemillis;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Long getUploadStartedAt() {
        return this.uploadStartedAt;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getViewed() {
        return this.viewed;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final String getWfName() {
        return this.wfName;
    }

    @NotNull
    public String toString() {
        return "ShareTaskSnapshot(shareId=" + this.shareId + ", stage=" + this.stage + ", shareCode=" + this.shareCode + ", shareStatus=" + this.shareStatus + ", previewPath=" + this.previewPath + ", coverUrl=" + this.coverUrl + ", uploadStartedAt=" + this.uploadStartedAt + ", updateTimemillis=" + this.updateTimemillis + ", expireTimeMillis=" + this.expireTimeMillis + ", viewed=" + this.viewed + ", failure=" + this.failure + ", backDialogShown=" + this.backDialogShown + ", templateId=" + this.templateId + ", wfName=" + this.wfName + ", deviceMac=" + this.deviceMac + ")";
    }

    public /* synthetic */ ShareTaskSnapshot(long j, ShareTaskStage shareTaskStage, String str, int i, String str2, String str3, Long l, long j2, Long l2, boolean z, ShareTaskFailure shareTaskFailure, boolean z2, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, shareTaskStage, str, i, str2, str3, l, j2, l2, z, shareTaskFailure, z2, (i2 & 4096) != 0 ? null : str4, (i2 & 8192) != 0 ? null : str5, (i2 & 16384) != 0 ? null : str6);
    }
}
