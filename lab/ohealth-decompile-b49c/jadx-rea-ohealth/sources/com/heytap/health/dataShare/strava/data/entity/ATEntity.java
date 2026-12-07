package com.heytap.health.dataShare.strava.data.entity;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J1\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/entity/ATEntity;", "", "athleteId", "", "accessToken", "", "expiresAt", "", "scope", "", "<init>", "(JLjava/lang/String;IZ)V", "getAthleteId", "()J", "setAthleteId", "(J)V", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "getExpiresAt", "()I", "setExpiresAt", "(I)V", "getScope", "()Z", "setScope", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class ATEntity {
    public static final int $stable = 8;

    @NotNull
    private String accessToken;
    private long athleteId;
    private int expiresAt;
    private boolean scope;

    public ATEntity(long j, @NotNull String accessToken, int i, boolean z) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.athleteId = j;
        this.accessToken = accessToken;
        this.expiresAt = i;
        this.scope = z;
    }

    public static /* synthetic */ ATEntity copy$default(ATEntity aTEntity, long j, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = aTEntity.athleteId;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = aTEntity.accessToken;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            i = aTEntity.expiresAt;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = aTEntity.scope;
        }
        return aTEntity.copy(j2, str2, i3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAthleteId() {
        return this.athleteId;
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
    public final boolean getScope() {
        return this.scope;
    }

    @NotNull
    public final ATEntity copy(long athleteId, @NotNull String accessToken, int expiresAt, boolean scope) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        return new ATEntity(athleteId, accessToken, expiresAt, scope);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ATEntity)) {
            return false;
        }
        ATEntity aTEntity = (ATEntity) other;
        return this.athleteId == aTEntity.athleteId && Intrinsics.areEqual(this.accessToken, aTEntity.accessToken) && this.expiresAt == aTEntity.expiresAt && this.scope == aTEntity.scope;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final long getAthleteId() {
        return this.athleteId;
    }

    public final int getExpiresAt() {
        return this.expiresAt;
    }

    public final boolean getScope() {
        return this.scope;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.athleteId) * 31) + this.accessToken.hashCode()) * 31) + Integer.hashCode(this.expiresAt)) * 31) + Boolean.hashCode(this.scope);
    }

    public final void setAccessToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessToken = str;
    }

    public final void setAthleteId(long j) {
        this.athleteId = j;
    }

    public final void setExpiresAt(int i) {
        this.expiresAt = i;
    }

    public final void setScope(boolean z) {
        this.scope = z;
    }

    @NotNull
    public String toString() {
        return "ATEntity(athleteId=" + this.athleteId + ", accessToken=" + this.accessToken + ", expiresAt=" + this.expiresAt + ", scope=" + this.scope + ")";
    }
}
