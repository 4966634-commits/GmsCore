package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ResponseRspData {
    private final int code;

    @Nullable
    private final Object data;

    @NotNull
    private final String message;

    @Nullable
    private final String reqId;

    public ResponseRspData(int i, @NotNull String message, @Nullable Object obj, @Nullable String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.data = obj;
        this.reqId = str;
    }

    public static /* synthetic */ ResponseRspData copy$default(ResponseRspData responseRspData, int i, String str, Object obj, String str2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = responseRspData.code;
        }
        if ((i2 & 2) != 0) {
            str = responseRspData.message;
        }
        if ((i2 & 4) != 0) {
            obj = responseRspData.data;
        }
        if ((i2 & 8) != 0) {
            str2 = responseRspData.reqId;
        }
        return responseRspData.copy(i, str, obj, str2);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final Object component3() {
        return this.data;
    }

    @Nullable
    public final String component4() {
        return this.reqId;
    }

    @NotNull
    public final ResponseRspData copy(int i, @NotNull String message, @Nullable Object obj, @Nullable String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ResponseRspData(i, message, obj, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseRspData)) {
            return false;
        }
        ResponseRspData responseRspData = (ResponseRspData) obj;
        return this.code == responseRspData.code && Intrinsics.areEqual(this.message, responseRspData.message) && Intrinsics.areEqual(this.data, responseRspData.data) && Intrinsics.areEqual(this.reqId, responseRspData.reqId);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final Object getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getReqId() {
        return this.reqId;
    }

    public int hashCode() {
        int iHashCode = (this.message.hashCode() + (Integer.hashCode(this.code) * 31)) * 31;
        Object obj = this.data;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.reqId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ResponseRspData(code=" + this.code + ", message=" + this.message + ", data=" + this.data + ", reqId=" + this.reqId + ")";
    }
}
