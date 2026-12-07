package com.heytap.health.watchface.provider.nfc;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/provider/nfc/ShareDataReq;", "", "deviceId", "", "uris", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getDeviceId", "()Ljava/lang/String;", "getUris", "()Ljava/util/List;", "setUris", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ShareDataReq {
    public static final int $stable = 8;

    @NotNull
    private final String deviceId;

    @NotNull
    private List<String> uris;

    public ShareDataReq(@NotNull String deviceId, @NotNull List<String> uris) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(uris, "uris");
        this.deviceId = deviceId;
        this.uris = uris;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShareDataReq copy$default(ShareDataReq shareDataReq, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareDataReq.deviceId;
        }
        if ((i & 2) != 0) {
            list = shareDataReq.uris;
        }
        return shareDataReq.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final List<String> component2() {
        return this.uris;
    }

    @NotNull
    public final ShareDataReq copy(@NotNull String deviceId, @NotNull List<String> uris) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(uris, "uris");
        return new ShareDataReq(deviceId, uris);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareDataReq)) {
            return false;
        }
        ShareDataReq shareDataReq = (ShareDataReq) other;
        return Intrinsics.areEqual(this.deviceId, shareDataReq.deviceId) && Intrinsics.areEqual(this.uris, shareDataReq.uris);
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final List<String> getUris() {
        return this.uris;
    }

    public int hashCode() {
        return (this.deviceId.hashCode() * 31) + this.uris.hashCode();
    }

    public final void setUris(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.uris = list;
    }

    @NotNull
    public String toString() {
        return "ShareDataReq(deviceId=" + this.deviceId + ", uris=" + this.uris + ")";
    }
}
