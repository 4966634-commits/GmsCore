package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\fR$\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0014\u0010\fR$\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0016\u0010\fR$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/awe;", "", "<init>", "()V", "", "requireOverlayBeforePresent", "overlayPresentReady", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZ)V", "d", "e", "()Z", "Lcom/oplus/aiunit/vision/awe$a;", "b", "()Lcom/oplus/aiunit/vision/awe$a;", "value", "Z", "c", "active", "getPendingOverlayGlSync", "pendingOverlayGlSync", "getSavedRequireOverlayBeforePresent", "savedRequireOverlayBeforePresent", "getSavedOverlayPresentReady", "savedOverlayPresentReady", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPresentationMutationGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationMutationGate.kt\ncom/heytap/health/video/depth/gl/PresentationMutationGate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
/* loaded from: classes10.dex */
public final class awe {

    /* renamed from: a, reason: from kotlin metadata */
    public volatile boolean active;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile boolean pendingOverlayGlSync;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean savedRequireOverlayBeforePresent;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean savedOverlayPresentReady = true;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/awe$a;", "", "", "requireOverlayBeforePresent", "overlayPresentReady", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "getRequireOverlayBeforePresent", "()Z", "b", "getOverlayPresentReady", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.awe$a, reason: from toString */
    public static final /* data */ class SavedOverlayPresentGate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean requireOverlayBeforePresent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean overlayPresentReady;

        public SavedOverlayPresentGate(boolean z, boolean z2) {
            this.requireOverlayBeforePresent = z;
            this.overlayPresentReady = z2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavedOverlayPresentGate)) {
                return false;
            }
            SavedOverlayPresentGate savedOverlayPresentGate = (SavedOverlayPresentGate) other;
            return this.requireOverlayBeforePresent == savedOverlayPresentGate.requireOverlayBeforePresent && this.overlayPresentReady == savedOverlayPresentGate.overlayPresentReady;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.requireOverlayBeforePresent) * 31) + Boolean.hashCode(this.overlayPresentReady);
        }

        @NotNull
        public String toString() {
            return "SavedOverlayPresentGate(requireOverlayBeforePresent=" + this.requireOverlayBeforePresent + ", overlayPresentReady=" + this.overlayPresentReady + ")";
        }
    }

    public final void a(boolean requireOverlayBeforePresent, boolean overlayPresentReady) {
        if (this.active) {
            throw new IllegalStateException("presentationMutation already active");
        }
        this.savedRequireOverlayBeforePresent = requireOverlayBeforePresent;
        this.savedOverlayPresentReady = overlayPresentReady;
        this.pendingOverlayGlSync = false;
        this.active = true;
    }

    @NotNull
    public final SavedOverlayPresentGate b() {
        if (!this.active) {
            throw new IllegalStateException("presentationMutation not active");
        }
        SavedOverlayPresentGate savedOverlayPresentGate = new SavedOverlayPresentGate(this.savedRequireOverlayBeforePresent, this.savedOverlayPresentReady);
        this.pendingOverlayGlSync = false;
        this.active = false;
        this.savedRequireOverlayBeforePresent = false;
        this.savedOverlayPresentReady = true;
        return savedOverlayPresentGate;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    public final void d() {
        if (this.active) {
            this.pendingOverlayGlSync = true;
        }
    }

    public final boolean e() {
        if (!this.active) {
            throw new IllegalStateException("presentationMutation not active");
        }
        boolean z = this.pendingOverlayGlSync;
        this.pendingOverlayGlSync = false;
        return z;
    }
}
