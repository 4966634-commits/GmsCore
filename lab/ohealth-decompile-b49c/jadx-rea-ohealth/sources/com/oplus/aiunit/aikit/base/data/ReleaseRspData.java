package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ReleaseRspData {

    @NotNull
    private final String msg;
    private final boolean result;

    public ReleaseRspData(boolean z, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.result = z;
        this.msg = msg;
    }

    public static /* synthetic */ ReleaseRspData copy$default(ReleaseRspData releaseRspData, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = releaseRspData.result;
        }
        if ((i & 2) != 0) {
            str = releaseRspData.msg;
        }
        return releaseRspData.copy(z, str);
    }

    public final boolean component1() {
        return this.result;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    @NotNull
    public final ReleaseRspData copy(boolean z, @NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new ReleaseRspData(z, msg);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReleaseRspData)) {
            return false;
        }
        ReleaseRspData releaseRspData = (ReleaseRspData) obj;
        return this.result == releaseRspData.result && Intrinsics.areEqual(this.msg, releaseRspData.msg);
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final boolean getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.msg.hashCode() + (Boolean.hashCode(this.result) * 31);
    }

    @NotNull
    public String toString() {
        return "ReleaseRspData(result=" + this.result + ", msg=" + this.msg + ")";
    }
}
