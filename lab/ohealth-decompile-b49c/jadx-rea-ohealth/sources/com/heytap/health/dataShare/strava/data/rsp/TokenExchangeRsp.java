package com.heytap.health.dataShare.strava.data.rsp;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/heytap/health/dataShare/strava/data/rsp/TokenExchangeRsp;", "", "tokenType", "", "expiresAt", "", "expiresIn", "refreshToken", "accessToken", "athlete", "Lcom/heytap/health/dataShare/strava/data/rsp/Athlete;", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Lcom/heytap/health/dataShare/strava/data/rsp/Athlete;)V", "getTokenType", "()Ljava/lang/String;", "getExpiresAt", "()I", "getExpiresIn", "getRefreshToken", "getAccessToken", "getAthlete", "()Lcom/heytap/health/dataShare/strava/data/rsp/Athlete;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class TokenExchangeRsp {
    public static final int $stable = 8;

    @SerializedName(zzfjs.zzae)
    @NotNull
    private final String accessToken;

    @SerializedName("athlete")
    @NotNull
    private final Athlete athlete;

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

    public TokenExchangeRsp(@NotNull String tokenType, int i, int i2, @NotNull String refreshToken, @NotNull String accessToken, @NotNull Athlete athlete) {
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(athlete, "athlete");
        this.tokenType = tokenType;
        this.expiresAt = i;
        this.expiresIn = i2;
        this.refreshToken = refreshToken;
        this.accessToken = accessToken;
        this.athlete = athlete;
    }

    public static /* synthetic */ TokenExchangeRsp copy$default(TokenExchangeRsp tokenExchangeRsp, String str, int i, int i2, String str2, String str3, Athlete athlete, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = tokenExchangeRsp.tokenType;
        }
        if ((i3 & 2) != 0) {
            i = tokenExchangeRsp.expiresAt;
        }
        if ((i3 & 4) != 0) {
            i2 = tokenExchangeRsp.expiresIn;
        }
        if ((i3 & 8) != 0) {
            str2 = tokenExchangeRsp.refreshToken;
        }
        if ((i3 & 16) != 0) {
            str3 = tokenExchangeRsp.accessToken;
        }
        if ((i3 & 32) != 0) {
            athlete = tokenExchangeRsp.athlete;
        }
        String str4 = str3;
        Athlete athlete2 = athlete;
        return tokenExchangeRsp.copy(str, i, i2, str2, str4, athlete2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* renamed from: component2, reason: from getter */
    public final int getExpiresAt() {
        return this.expiresAt;
    }

    /* renamed from: component3, reason: from getter */
    public final int getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final Athlete getAthlete() {
        return this.athlete;
    }

    @NotNull
    public final TokenExchangeRsp copy(@NotNull String tokenType, int expiresAt, int expiresIn, @NotNull String refreshToken, @NotNull String accessToken, @NotNull Athlete athlete) {
        Intrinsics.checkNotNullParameter(tokenType, "tokenType");
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(athlete, "athlete");
        return new TokenExchangeRsp(tokenType, expiresAt, expiresIn, refreshToken, accessToken, athlete);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenExchangeRsp)) {
            return false;
        }
        TokenExchangeRsp tokenExchangeRsp = (TokenExchangeRsp) other;
        return Intrinsics.areEqual(this.tokenType, tokenExchangeRsp.tokenType) && this.expiresAt == tokenExchangeRsp.expiresAt && this.expiresIn == tokenExchangeRsp.expiresIn && Intrinsics.areEqual(this.refreshToken, tokenExchangeRsp.refreshToken) && Intrinsics.areEqual(this.accessToken, tokenExchangeRsp.accessToken) && Intrinsics.areEqual(this.athlete, tokenExchangeRsp.athlete);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final Athlete getAthlete() {
        return this.athlete;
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
        return (((((((((this.tokenType.hashCode() * 31) + Integer.hashCode(this.expiresAt)) * 31) + Integer.hashCode(this.expiresIn)) * 31) + this.refreshToken.hashCode()) * 31) + this.accessToken.hashCode()) * 31) + this.athlete.hashCode();
    }

    @NotNull
    public String toString() {
        return "TokenExchangeRsp(tokenType=" + this.tokenType + ", expiresAt=" + this.expiresAt + ", expiresIn=" + this.expiresIn + ", refreshToken=" + this.refreshToken + ", accessToken=" + this.accessToken + ", athlete=" + this.athlete + ")";
    }
}
