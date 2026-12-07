package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastConsentSurface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u001c\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/m1k;", "", "", "sessionAllowed", "sessionSuppressed", "promptVisible", "Lcom/oplus/aiunit/vision/o3p;", "pendingDisplayData", "Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "consentSurface", "<init>", "(ZZZLcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/manager/SportCastConsentSurface;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZZLcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/manager/SportCastConsentSurface;)Lcom/oplus/aiunit/vision/m1k;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "f", "()Z", "b", "g", "c", "e", "d", "Lcom/oplus/aiunit/vision/o3p;", "()Lcom/oplus/aiunit/vision/o3p;", "Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "()Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.m1k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastLaunchConsentState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean sessionAllowed;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean sessionSuppressed;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean promptVisible;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final WatchSportDisplayData pendingDisplayData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastConsentSurface consentSurface;

    public SportCastLaunchConsentState() {
        this(false, false, false, null, null, 31, null);
    }

    public static /* synthetic */ SportCastLaunchConsentState b(SportCastLaunchConsentState sportCastLaunchConsentState, boolean z, boolean z2, boolean z3, WatchSportDisplayData watchSportDisplayData, SportCastConsentSurface sportCastConsentSurface, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sportCastLaunchConsentState.sessionAllowed;
        }
        if ((i & 2) != 0) {
            z2 = sportCastLaunchConsentState.sessionSuppressed;
        }
        if ((i & 4) != 0) {
            z3 = sportCastLaunchConsentState.promptVisible;
        }
        if ((i & 8) != 0) {
            watchSportDisplayData = sportCastLaunchConsentState.pendingDisplayData;
        }
        if ((i & 16) != 0) {
            sportCastConsentSurface = sportCastLaunchConsentState.consentSurface;
        }
        SportCastConsentSurface sportCastConsentSurface2 = sportCastConsentSurface;
        boolean z4 = z3;
        return sportCastLaunchConsentState.a(z, z2, z4, watchSportDisplayData, sportCastConsentSurface2);
    }

    @NotNull
    public final SportCastLaunchConsentState a(boolean sessionAllowed, boolean sessionSuppressed, boolean promptVisible, @Nullable WatchSportDisplayData pendingDisplayData, @NotNull SportCastConsentSurface consentSurface) {
        Intrinsics.checkNotNullParameter(consentSurface, "consentSurface");
        return new SportCastLaunchConsentState(sessionAllowed, sessionSuppressed, promptVisible, pendingDisplayData, consentSurface);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SportCastConsentSurface getConsentSurface() {
        return this.consentSurface;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final WatchSportDisplayData getPendingDisplayData() {
        return this.pendingDisplayData;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getPromptVisible() {
        return this.promptVisible;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastLaunchConsentState)) {
            return false;
        }
        SportCastLaunchConsentState sportCastLaunchConsentState = (SportCastLaunchConsentState) other;
        return this.sessionAllowed == sportCastLaunchConsentState.sessionAllowed && this.sessionSuppressed == sportCastLaunchConsentState.sessionSuppressed && this.promptVisible == sportCastLaunchConsentState.promptVisible && Intrinsics.areEqual(this.pendingDisplayData, sportCastLaunchConsentState.pendingDisplayData) && this.consentSurface == sportCastLaunchConsentState.consentSurface;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getSessionAllowed() {
        return this.sessionAllowed;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getSessionSuppressed() {
        return this.sessionSuppressed;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.sessionAllowed) * 31) + Boolean.hashCode(this.sessionSuppressed)) * 31) + Boolean.hashCode(this.promptVisible)) * 31;
        WatchSportDisplayData watchSportDisplayData = this.pendingDisplayData;
        return ((iHashCode + (watchSportDisplayData == null ? 0 : watchSportDisplayData.hashCode())) * 31) + this.consentSurface.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportCastLaunchConsentState(sessionAllowed=" + this.sessionAllowed + ", sessionSuppressed=" + this.sessionSuppressed + ", promptVisible=" + this.promptVisible + ", pendingDisplayData=" + this.pendingDisplayData + ", consentSurface=" + this.consentSurface + ")";
    }

    public SportCastLaunchConsentState(boolean z, boolean z2, boolean z3, @Nullable WatchSportDisplayData watchSportDisplayData, @NotNull SportCastConsentSurface consentSurface) {
        Intrinsics.checkNotNullParameter(consentSurface, "consentSurface");
        this.sessionAllowed = z;
        this.sessionSuppressed = z2;
        this.promptVisible = z3;
        this.pendingDisplayData = watchSportDisplayData;
        this.consentSurface = consentSurface;
    }

    public /* synthetic */ SportCastLaunchConsentState(boolean z, boolean z2, boolean z3, WatchSportDisplayData watchSportDisplayData, SportCastConsentSurface sportCastConsentSurface, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? null : watchSportDisplayData, (i & 16) != 0 ? SportCastConsentSurface.NONE : sportCastConsentSurface);
    }
}
