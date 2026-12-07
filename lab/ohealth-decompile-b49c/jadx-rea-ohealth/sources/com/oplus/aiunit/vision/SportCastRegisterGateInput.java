package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sport.cast.SportCastQueryMode;
import com.heytap.sports.cast.manager.SportCastConsentSurface;
import com.heytap.sports.cast.watch.protocol.SportCastOperateSource;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010*\u001a\u0004\b\u001a\u0010+R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b\"\u0010(R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b\u001e\u0010(¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/g2k;", "", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "sessionSource", "Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "operateSource", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", "queryMode", "", "sessionAllowed", "sessionSuppressed", "Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "consentSurface", "mainAppForeground", "courseProjectionActive", "<init>", "(Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;Lcom/heytap/health/sport/cast/SportCastQueryMode;ZZLcom/heytap/sports/cast/manager/SportCastConsentSurface;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "g", "()Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "b", "Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "d", "()Lcom/heytap/sports/cast/watch/protocol/SportCastOperateSource;", "c", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", "e", "()Lcom/heytap/health/sport/cast/SportCastQueryMode;", "Z", "f", "()Z", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "()Lcom/heytap/sports/cast/manager/SportCastConsentSurface;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.g2k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastRegisterGateInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportSessionSource sessionSource;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastOperateSource operateSource;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastQueryMode queryMode;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean sessionAllowed;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean sessionSuppressed;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final SportCastConsentSurface consentSurface;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean mainAppForeground;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean courseProjectionActive;

    public SportCastRegisterGateInput(@NotNull SportSessionSource sessionSource, @NotNull SportCastOperateSource operateSource, @NotNull SportCastQueryMode queryMode, boolean z, boolean z2, @NotNull SportCastConsentSurface consentSurface, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(sessionSource, "sessionSource");
        Intrinsics.checkNotNullParameter(operateSource, "operateSource");
        Intrinsics.checkNotNullParameter(queryMode, "queryMode");
        Intrinsics.checkNotNullParameter(consentSurface, "consentSurface");
        this.sessionSource = sessionSource;
        this.operateSource = operateSource;
        this.queryMode = queryMode;
        this.sessionAllowed = z;
        this.sessionSuppressed = z2;
        this.consentSurface = consentSurface;
        this.mainAppForeground = z3;
        this.courseProjectionActive = z4;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SportCastConsentSurface getConsentSurface() {
        return this.consentSurface;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getCourseProjectionActive() {
        return this.courseProjectionActive;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getMainAppForeground() {
        return this.mainAppForeground;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SportCastOperateSource getOperateSource() {
        return this.operateSource;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SportCastQueryMode getQueryMode() {
        return this.queryMode;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastRegisterGateInput)) {
            return false;
        }
        SportCastRegisterGateInput sportCastRegisterGateInput = (SportCastRegisterGateInput) other;
        return this.sessionSource == sportCastRegisterGateInput.sessionSource && this.operateSource == sportCastRegisterGateInput.operateSource && this.queryMode == sportCastRegisterGateInput.queryMode && this.sessionAllowed == sportCastRegisterGateInput.sessionAllowed && this.sessionSuppressed == sportCastRegisterGateInput.sessionSuppressed && this.consentSurface == sportCastRegisterGateInput.consentSurface && this.mainAppForeground == sportCastRegisterGateInput.mainAppForeground && this.courseProjectionActive == sportCastRegisterGateInput.courseProjectionActive;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getSessionAllowed() {
        return this.sessionAllowed;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final SportSessionSource getSessionSource() {
        return this.sessionSource;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getSessionSuppressed() {
        return this.sessionSuppressed;
    }

    public int hashCode() {
        return (((((((((((((this.sessionSource.hashCode() * 31) + this.operateSource.hashCode()) * 31) + this.queryMode.hashCode()) * 31) + Boolean.hashCode(this.sessionAllowed)) * 31) + Boolean.hashCode(this.sessionSuppressed)) * 31) + this.consentSurface.hashCode()) * 31) + Boolean.hashCode(this.mainAppForeground)) * 31) + Boolean.hashCode(this.courseProjectionActive);
    }

    @NotNull
    public String toString() {
        return "SportCastRegisterGateInput(sessionSource=" + this.sessionSource + ", operateSource=" + this.operateSource + ", queryMode=" + this.queryMode + ", sessionAllowed=" + this.sessionAllowed + ", sessionSuppressed=" + this.sessionSuppressed + ", consentSurface=" + this.consentSurface + ", mainAppForeground=" + this.mainAppForeground + ", courseProjectionActive=" + this.courseProjectionActive + ")";
    }
}
