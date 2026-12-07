package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.cast.SportCastQueryMode;
import com.heytap.sports.cast.manager.SportCastLaunchSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/k1k;", "", "Lcom/heytap/sports/cast/manager/SportCastLaunchSource;", "source", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", "queryMode", "", "sessionAllowed", "sessionSuppressed", "promptVisible", "<init>", "(Lcom/heytap/sports/cast/manager/SportCastLaunchSource;Lcom/heytap/health/sport/cast/SportCastQueryMode;ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/SportCastLaunchSource;", "e", "()Lcom/heytap/sports/cast/manager/SportCastLaunchSource;", "b", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", "()Lcom/heytap/health/sport/cast/SportCastQueryMode;", "c", "Z", "()Z", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.k1k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastLaunchConsentInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastLaunchSource source;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastQueryMode queryMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean sessionAllowed;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean sessionSuppressed;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean promptVisible;

    public SportCastLaunchConsentInput(@NotNull SportCastLaunchSource source, @NotNull SportCastQueryMode queryMode, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(queryMode, "queryMode");
        this.source = source;
        this.queryMode = queryMode;
        this.sessionAllowed = z;
        this.sessionSuppressed = z2;
        this.promptVisible = z3;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getPromptVisible() {
        return this.promptVisible;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SportCastQueryMode getQueryMode() {
        return this.queryMode;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSessionAllowed() {
        return this.sessionAllowed;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getSessionSuppressed() {
        return this.sessionSuppressed;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SportCastLaunchSource getSource() {
        return this.source;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastLaunchConsentInput)) {
            return false;
        }
        SportCastLaunchConsentInput sportCastLaunchConsentInput = (SportCastLaunchConsentInput) other;
        return this.source == sportCastLaunchConsentInput.source && this.queryMode == sportCastLaunchConsentInput.queryMode && this.sessionAllowed == sportCastLaunchConsentInput.sessionAllowed && this.sessionSuppressed == sportCastLaunchConsentInput.sessionSuppressed && this.promptVisible == sportCastLaunchConsentInput.promptVisible;
    }

    public int hashCode() {
        return (((((((this.source.hashCode() * 31) + this.queryMode.hashCode()) * 31) + Boolean.hashCode(this.sessionAllowed)) * 31) + Boolean.hashCode(this.sessionSuppressed)) * 31) + Boolean.hashCode(this.promptVisible);
    }

    @NotNull
    public String toString() {
        return "SportCastLaunchConsentInput(source=" + this.source + ", queryMode=" + this.queryMode + ", sessionAllowed=" + this.sessionAllowed + ", sessionSuppressed=" + this.sessionSuppressed + ", promptVisible=" + this.promptVisible + ")";
    }
}
