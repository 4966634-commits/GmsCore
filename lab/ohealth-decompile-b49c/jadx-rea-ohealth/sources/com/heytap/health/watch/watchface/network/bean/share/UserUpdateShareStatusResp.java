package com.heytap.health.watch.watchface.network.bean.share;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watch/watchface/network/bean/share/UserUpdateShareStatusResp;", "", "shareId", "", "shareStatus", "", "<init>", "(JI)V", "getShareId", "()J", "getShareStatus", "()I", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class UserUpdateShareStatusResp {
    public static final int $stable = 0;
    private final long shareId;
    private final int shareStatus;

    public UserUpdateShareStatusResp() {
        this(0L, 0, 3, null);
    }

    public static /* synthetic */ UserUpdateShareStatusResp copy$default(UserUpdateShareStatusResp userUpdateShareStatusResp, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = userUpdateShareStatusResp.shareId;
        }
        if ((i2 & 2) != 0) {
            i = userUpdateShareStatusResp.shareStatus;
        }
        return userUpdateShareStatusResp.copy(j, i);
    }

    /* renamed from: component1, reason: from getter */
    public final long getShareId() {
        return this.shareId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getShareStatus() {
        return this.shareStatus;
    }

    @NotNull
    public final UserUpdateShareStatusResp copy(long shareId, int shareStatus) {
        return new UserUpdateShareStatusResp(shareId, shareStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserUpdateShareStatusResp)) {
            return false;
        }
        UserUpdateShareStatusResp userUpdateShareStatusResp = (UserUpdateShareStatusResp) other;
        return this.shareId == userUpdateShareStatusResp.shareId && this.shareStatus == userUpdateShareStatusResp.shareStatus;
    }

    public final long getShareId() {
        return this.shareId;
    }

    public final int getShareStatus() {
        return this.shareStatus;
    }

    public int hashCode() {
        return (Long.hashCode(this.shareId) * 31) + Integer.hashCode(this.shareStatus);
    }

    @NotNull
    public String toString() {
        return "UserUpdateShareStatusResp(shareId=" + this.shareId + ", shareStatus=" + this.shareStatus + ")";
    }

    public UserUpdateShareStatusResp(long j, int i) {
        this.shareId = j;
        this.shareStatus = i;
    }

    public /* synthetic */ UserUpdateShareStatusResp(long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0 : i);
    }
}
