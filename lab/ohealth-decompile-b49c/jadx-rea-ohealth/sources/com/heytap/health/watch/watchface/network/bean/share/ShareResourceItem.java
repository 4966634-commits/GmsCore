package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ShareResourceItem;", "", "partId", "", "fileUrl", "fileKey", "fileType", "sha256", "size", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getPartId", "()Ljava/lang/String;", "getFileUrl", "getFileKey", "getFileType", "getSha256", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/heytap/health/watch/watchface/network/bean/share/ShareResourceItem;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ShareResourceItem {
    public static final int $stable = 0;

    @Nullable
    private final String fileKey;

    @Nullable
    private final String fileType;

    @Nullable
    private final String fileUrl;

    @Nullable
    private final String partId;

    @Nullable
    private final String sha256;

    @Nullable
    private final Long size;

    public ShareResourceItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ShareResourceItem copy$default(ShareResourceItem shareResourceItem, String str, String str2, String str3, String str4, String str5, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareResourceItem.partId;
        }
        if ((i & 2) != 0) {
            str2 = shareResourceItem.fileUrl;
        }
        if ((i & 4) != 0) {
            str3 = shareResourceItem.fileKey;
        }
        if ((i & 8) != 0) {
            str4 = shareResourceItem.fileType;
        }
        if ((i & 16) != 0) {
            str5 = shareResourceItem.sha256;
        }
        if ((i & 32) != 0) {
            l = shareResourceItem.size;
        }
        String str6 = str5;
        Long l2 = l;
        return shareResourceItem.copy(str, str2, str3, str4, str6, l2);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getPartId() {
        return this.partId;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getFileKey() {
        return this.fileKey;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    @NotNull
    public final ShareResourceItem copy(@Nullable String partId, @Nullable String fileUrl, @Nullable String fileKey, @Nullable String fileType, @Nullable String sha256, @Nullable Long size) {
        return new ShareResourceItem(partId, fileUrl, fileKey, fileType, sha256, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareResourceItem)) {
            return false;
        }
        ShareResourceItem shareResourceItem = (ShareResourceItem) other;
        return Intrinsics.areEqual(this.partId, shareResourceItem.partId) && Intrinsics.areEqual(this.fileUrl, shareResourceItem.fileUrl) && Intrinsics.areEqual(this.fileKey, shareResourceItem.fileKey) && Intrinsics.areEqual(this.fileType, shareResourceItem.fileType) && Intrinsics.areEqual(this.sha256, shareResourceItem.sha256) && Intrinsics.areEqual(this.size, shareResourceItem.size);
    }

    @Nullable
    public final String getFileKey() {
        return this.fileKey;
    }

    @Nullable
    public final String getFileType() {
        return this.fileType;
    }

    @Nullable
    public final String getFileUrl() {
        return this.fileUrl;
    }

    @Nullable
    public final String getPartId() {
        return this.partId;
    }

    @Nullable
    public final String getSha256() {
        return this.sha256;
    }

    @Nullable
    public final Long getSize() {
        return this.size;
    }

    public int hashCode() {
        String str = this.partId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fileUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fileKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.fileType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sha256;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.size;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShareResourceItem(partId=" + this.partId + ", fileUrl=" + this.fileUrl + ", fileKey=" + this.fileKey + ", fileType=" + this.fileType + ", sha256=" + this.sha256 + ", size=" + this.size + ")";
    }

    public ShareResourceItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Long l) {
        this.partId = str;
        this.fileUrl = str2;
        this.fileKey = str3;
        this.fileType = str4;
        this.sha256 = str5;
        this.size = l;
    }

    public /* synthetic */ ShareResourceItem(String str, String str2, String str3, String str4, String str5, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : l);
    }
}
