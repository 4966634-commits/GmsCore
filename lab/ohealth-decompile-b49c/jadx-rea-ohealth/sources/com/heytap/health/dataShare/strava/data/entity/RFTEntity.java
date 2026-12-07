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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/dataShare/strava/data/entity/RFTEntity;", "", "athleteId", "", "refreshToken", "", "scope", "", "<init>", "(JLjava/lang/String;Z)V", "getAthleteId", "()J", "setAthleteId", "(J)V", "getRefreshToken", "()Ljava/lang/String;", "setRefreshToken", "(Ljava/lang/String;)V", "getScope", "()Z", "setScope", "(Z)V", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class RFTEntity {
    public static final int $stable = 8;
    private long athleteId;

    @NotNull
    private String refreshToken;
    private boolean scope;

    public RFTEntity(long j, @NotNull String refreshToken, boolean z) {
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        this.athleteId = j;
        this.refreshToken = refreshToken;
        this.scope = z;
    }

    public static /* synthetic */ RFTEntity copy$default(RFTEntity rFTEntity, long j, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = rFTEntity.athleteId;
        }
        if ((i & 2) != 0) {
            str = rFTEntity.refreshToken;
        }
        if ((i & 4) != 0) {
            z = rFTEntity.scope;
        }
        return rFTEntity.copy(j, str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAthleteId() {
        return this.athleteId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getScope() {
        return this.scope;
    }

    @NotNull
    public final RFTEntity copy(long athleteId, @NotNull String refreshToken, boolean scope) {
        Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
        return new RFTEntity(athleteId, refreshToken, scope);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RFTEntity)) {
            return false;
        }
        RFTEntity rFTEntity = (RFTEntity) other;
        return this.athleteId == rFTEntity.athleteId && Intrinsics.areEqual(this.refreshToken, rFTEntity.refreshToken) && this.scope == rFTEntity.scope;
    }

    public final long getAthleteId() {
        return this.athleteId;
    }

    @NotNull
    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public final boolean getScope() {
        return this.scope;
    }

    public int hashCode() {
        return (((Long.hashCode(this.athleteId) * 31) + this.refreshToken.hashCode()) * 31) + Boolean.hashCode(this.scope);
    }

    public final void setAthleteId(long j) {
        this.athleteId = j;
    }

    public final void setRefreshToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.refreshToken = str;
    }

    public final void setScope(boolean z) {
        this.scope = z;
    }

    @NotNull
    public String toString() {
        return "RFTEntity(athleteId=" + this.athleteId + ", refreshToken=" + this.refreshToken + ", scope=" + this.scope + ")";
    }
}
