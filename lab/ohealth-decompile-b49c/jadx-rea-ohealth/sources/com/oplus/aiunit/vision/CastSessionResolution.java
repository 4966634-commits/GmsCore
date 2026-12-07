package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sports.cast.manager.CastSessionToken;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/d13;", "", "Lcom/heytap/sports/cast/manager/b;", zzfjs.zzad, "", "isNewGeneration", "isTerminalGeneration", "<init>", "(Lcom/heytap/sports/cast/manager/b;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/b;", "()Lcom/heytap/sports/cast/manager/b;", "b", "Z", "()Z", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.d13, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CastSessionResolution {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CastSessionToken token;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isNewGeneration;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isTerminalGeneration;

    public CastSessionResolution(@NotNull CastSessionToken token, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        this.isNewGeneration = z;
        this.isTerminalGeneration = z2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CastSessionToken getToken() {
        return this.token;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsNewGeneration() {
        return this.isNewGeneration;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsTerminalGeneration() {
        return this.isTerminalGeneration;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastSessionResolution)) {
            return false;
        }
        CastSessionResolution castSessionResolution = (CastSessionResolution) other;
        return Intrinsics.areEqual(this.token, castSessionResolution.token) && this.isNewGeneration == castSessionResolution.isNewGeneration && this.isTerminalGeneration == castSessionResolution.isTerminalGeneration;
    }

    public int hashCode() {
        return (((this.token.hashCode() * 31) + Boolean.hashCode(this.isNewGeneration)) * 31) + Boolean.hashCode(this.isTerminalGeneration);
    }

    @NotNull
    public String toString() {
        return "CastSessionResolution(token=" + this.token + ", isNewGeneration=" + this.isNewGeneration + ", isTerminalGeneration=" + this.isTerminalGeneration + ")";
    }
}
