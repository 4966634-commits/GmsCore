package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b \u0010\u001d¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/i1k;", "", "", "broadcastAction", "", "modeIsFloatWindow", "lockParkedFromFloat", "notificationsEnabled", "exerciseActive", "inEndState", "uiSuppressedByUser", "launchConsentAllowsCastUi", "sportNotificationSuppressed", "keyguardLocked", "<init>", "(Ljava/lang/String;ZZZZZZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Z", "g", "()Z", "c", "f", "d", CmcdData.STREAMING_FORMAT_HLS, "e", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.i1k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportCastKeyguardSurfaceInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String broadcastAction;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean modeIsFloatWindow;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean lockParkedFromFloat;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean notificationsEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean exerciseActive;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean inEndState;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean uiSuppressedByUser;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean launchConsentAllowsCastUi;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean sportNotificationSuppressed;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean keyguardLocked;

    public SportCastKeyguardSurfaceInput(@NotNull String broadcastAction, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(broadcastAction, "broadcastAction");
        this.broadcastAction = broadcastAction;
        this.modeIsFloatWindow = z;
        this.lockParkedFromFloat = z2;
        this.notificationsEnabled = z3;
        this.exerciseActive = z4;
        this.inEndState = z5;
        this.uiSuppressedByUser = z6;
        this.launchConsentAllowsCastUi = z7;
        this.sportNotificationSuppressed = z8;
        this.keyguardLocked = z9;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBroadcastAction() {
        return this.broadcastAction;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getExerciseActive() {
        return this.exerciseActive;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getInEndState() {
        return this.inEndState;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getKeyguardLocked() {
        return this.keyguardLocked;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getLaunchConsentAllowsCastUi() {
        return this.launchConsentAllowsCastUi;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportCastKeyguardSurfaceInput)) {
            return false;
        }
        SportCastKeyguardSurfaceInput sportCastKeyguardSurfaceInput = (SportCastKeyguardSurfaceInput) other;
        return Intrinsics.areEqual(this.broadcastAction, sportCastKeyguardSurfaceInput.broadcastAction) && this.modeIsFloatWindow == sportCastKeyguardSurfaceInput.modeIsFloatWindow && this.lockParkedFromFloat == sportCastKeyguardSurfaceInput.lockParkedFromFloat && this.notificationsEnabled == sportCastKeyguardSurfaceInput.notificationsEnabled && this.exerciseActive == sportCastKeyguardSurfaceInput.exerciseActive && this.inEndState == sportCastKeyguardSurfaceInput.inEndState && this.uiSuppressedByUser == sportCastKeyguardSurfaceInput.uiSuppressedByUser && this.launchConsentAllowsCastUi == sportCastKeyguardSurfaceInput.launchConsentAllowsCastUi && this.sportNotificationSuppressed == sportCastKeyguardSurfaceInput.sportNotificationSuppressed && this.keyguardLocked == sportCastKeyguardSurfaceInput.keyguardLocked;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getLockParkedFromFloat() {
        return this.lockParkedFromFloat;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getModeIsFloatWindow() {
        return this.modeIsFloatWindow;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getNotificationsEnabled() {
        return this.notificationsEnabled;
    }

    public int hashCode() {
        return (((((((((((((((((this.broadcastAction.hashCode() * 31) + Boolean.hashCode(this.modeIsFloatWindow)) * 31) + Boolean.hashCode(this.lockParkedFromFloat)) * 31) + Boolean.hashCode(this.notificationsEnabled)) * 31) + Boolean.hashCode(this.exerciseActive)) * 31) + Boolean.hashCode(this.inEndState)) * 31) + Boolean.hashCode(this.uiSuppressedByUser)) * 31) + Boolean.hashCode(this.launchConsentAllowsCastUi)) * 31) + Boolean.hashCode(this.sportNotificationSuppressed)) * 31) + Boolean.hashCode(this.keyguardLocked);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSportNotificationSuppressed() {
        return this.sportNotificationSuppressed;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getUiSuppressedByUser() {
        return this.uiSuppressedByUser;
    }

    @NotNull
    public String toString() {
        return "SportCastKeyguardSurfaceInput(broadcastAction=" + this.broadcastAction + ", modeIsFloatWindow=" + this.modeIsFloatWindow + ", lockParkedFromFloat=" + this.lockParkedFromFloat + ", notificationsEnabled=" + this.notificationsEnabled + ", exerciseActive=" + this.exerciseActive + ", inEndState=" + this.inEndState + ", uiSuppressedByUser=" + this.uiSuppressedByUser + ", launchConsentAllowsCastUi=" + this.launchConsentAllowsCastUi + ", sportNotificationSuppressed=" + this.sportNotificationSuppressed + ", keyguardLocked=" + this.keyguardLocked + ")";
    }
}
