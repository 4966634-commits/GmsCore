package com.heytap.health.dataShare.strava.data.rsp;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/rsp/RefreshTokenRsp;", "", "tokenType", "", "accessToken", "expiresAt", "", "expiresIn", "refreshToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", "getTokenType", "()Ljava/lang/String;", "getAccessToken", "getExpiresAt", "()I", "getExpiresIn", "getRefreshToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class RefreshTokenRsp {
    public static final int $stable = 0;

    @SerializedName(zzfjs.zzae)
    @NotNull
    private final String accessToken;

    @SerializedName("expires_at")
    private final int expiresAt;

    @SerializedName("expires_in")
    private final int expiresIn;

    @SerializedName("refresh_token")
    @NotNull
    private final String refreshToken;

    @SerializedName("token_type")
    @NotNull
    private final String tokenType;

    public RefreshTokenRsp(@NotNull String tokenType, @NotNull String accessToken, int i, int i2, @NotNull String refreshToken) {
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        this.tokenType = tokenType;
        this.accessToken = accessToken;
        this.expiresAt = i;
        this.expiresIn = i2;
        this.refreshToken = refreshToken;
    }

    public static /* synthetic */ RefreshTokenRsp copy$default(RefreshTokenRsp refreshTokenRsp, String str, String str2, int i, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = refreshTokenRsp.tokenType;
        }
        if ((i3 & 2) != 0) {
            str2 = refreshTokenRsp.accessToken;
        }
        if ((i3 & 4) != 0) {
            i = refreshTokenRsp.expiresAt;
        }
        if ((i3 & 8) != 0) {
            i2 = refreshTokenRsp.expiresIn;
        }
        if ((i3 & 16) != 0) {
            str3 = refreshTokenRsp.refreshToken;
        }
        String str4 = str3;
        int i4 = i;
        return refreshTokenRsp.copy(str, str2, i4, i2, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    /* renamed from: component3, reason: from getter */
    public final int getExpiresAt() {
        return this.expiresAt;
    }

    /* renamed from: component4, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    public final RefreshTokenRsp copy(@NotNull String tokenType, @NotNull String accessToken, int expiresAt, int expiresIn, @NotNull String refreshToken) {
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        return new RefreshTokenRsp(tokenType, accessToken, expiresAt, expiresIn, refreshToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshTokenRsp)) {
            return false;
        }
        RefreshTokenRsp refreshTokenRsp = (RefreshTokenRsp) other;
        return Intrinsics.areEqual(this.tokenType, refreshTokenRsp.tokenType) && Intrinsics.areEqual(this.accessToken, refreshTokenRsp.accessToken) && this.expiresAt == refreshTokenRsp.expiresAt && this.expiresIn == refreshTokenRsp.expiresIn && Intrinsics.areEqual(this.refreshToken, refreshTokenRsp.refreshToken);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final int getExpiresAt() {
        return this.expiresAt;
    }

    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    public final String getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        return (((((((this.tokenType.hashCode() * 31) + this.accessToken.hashCode()) * 31) + Integer.hashCode(this.expiresAt)) * 31) + Integer.hashCode(this.expiresIn)) * 31) + this.refreshToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "RefreshTokenRsp(tokenType=" + this.tokenType + ", accessToken=" + this.accessToken + ", expiresAt=" + this.expiresAt + ", expiresIn=" + this.expiresIn + ", refreshToken=" + this.refreshToken + ")";
    }
}
