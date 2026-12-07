package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ErrorRsp {

    @SerializedName("errorCode")
    private final int errorCode;

    @SerializedName("errorMsg")
    @Nullable
    private final String errorMsg;

    @SerializedName("expends")
    @Nullable
    private final String expends;

    public ErrorRsp(int i, @Nullable String str, @Nullable String str2) {
        this.errorCode = i;
        this.errorMsg = str;
        this.expends = str2;
    }

    public static /* synthetic */ ErrorRsp copy$default(ErrorRsp errorRsp, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorRsp.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = errorRsp.errorMsg;
        }
        if ((i2 & 4) != 0) {
            str2 = errorRsp.expends;
        }
        return errorRsp.copy(i, str, str2);
    }

    public final int component1() {
        return this.errorCode;
    }

    @Nullable
    public final String component2() {
        return this.errorMsg;
    }

    @Nullable
    public final String component3() {
        return this.expends;
    }

    @NotNull
    public final ErrorRsp copy(int i, @Nullable String str, @Nullable String str2) {
        return new ErrorRsp(i, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorRsp)) {
            return false;
        }
        ErrorRsp errorRsp = (ErrorRsp) obj;
        return this.errorCode == errorRsp.errorCode && Intrinsics.areEqual(this.errorMsg, errorRsp.errorMsg) && Intrinsics.areEqual(this.expends, errorRsp.expends);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @Nullable
    public final String getExpends() {
        return this.expends;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.expends;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ErrorRsp{, errorCode='" + this.errorCode + "', errorMsg='" + this.errorMsg + "', expends='" + this.expends + "'}";
    }
}
