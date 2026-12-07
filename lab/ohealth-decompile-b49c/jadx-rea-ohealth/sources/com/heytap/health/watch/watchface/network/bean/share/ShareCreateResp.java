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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/ShareCreateResp;", "", "shareId", "", "shareCode", "", "shareStatus", "", "<init>", "(JLjava/lang/String;I)V", "getShareId", "()J", "getShareCode", "()Ljava/lang/String;", "getShareStatus", "()I", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ShareCreateResp {
    public static final int $stable = 0;

    @Nullable
    private final String shareCode;
    private final long shareId;
    private final int shareStatus;

    public ShareCreateResp() {
        this(0L, null, 0, 7, null);
    }

    public static /* synthetic */ ShareCreateResp copy$default(ShareCreateResp shareCreateResp, long j, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = shareCreateResp.shareId;
        }
        if ((i2 & 2) != 0) {
            str = shareCreateResp.shareCode;
        }
        if ((i2 & 4) != 0) {
            i = shareCreateResp.shareStatus;
        }
        return shareCreateResp.copy(j, str, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getShareId() {
        return this.shareId;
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
    public final ShareCreateResp copy(long shareId, @Nullable String shareCode, int shareStatus) {
        return new ShareCreateResp(shareId, shareCode, shareStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareCreateResp)) {
            return false;
        }
        ShareCreateResp shareCreateResp = (ShareCreateResp) other;
        return this.shareId == shareCreateResp.shareId && Intrinsics.areEqual(this.shareCode, shareCreateResp.shareCode) && this.shareStatus == shareCreateResp.shareStatus;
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

    public int hashCode() {
        int iHashCode = Long.hashCode(this.shareId) * 31;
        String str = this.shareCode;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.shareStatus);
    }

    @NotNull
    public String toString() {
        return "ShareCreateResp(shareId=" + this.shareId + ", shareCode=" + this.shareCode + ", shareStatus=" + this.shareStatus + ")";
    }

    public ShareCreateResp(long j, @Nullable String str, int i) {
        this.shareId = j;
        this.shareCode = str;
        this.shareStatus = i;
    }

    public /* synthetic */ ShareCreateResp(long j, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0 : i);
    }
}
