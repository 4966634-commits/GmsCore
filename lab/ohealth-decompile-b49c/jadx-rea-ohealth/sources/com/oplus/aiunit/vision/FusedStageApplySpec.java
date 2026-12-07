package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u0018\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/r98;", "", "Landroid/net/Uri;", "originalUri", "fusedUri", "", "forceReload", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "", "resumePositionMs", "<init>", "(Landroid/net/Uri;Landroid/net/Uri;ZLjava/lang/Boolean;Ljava/lang/Boolean;Lcom/oplus/aiunit/vision/dxd;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "d", "()Landroid/net/Uri;", "b", "c", "Z", "()Z", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "e", "f", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "g", "Ljava/lang/Long;", "()Ljava/lang/Long;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.r98, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class FusedStageApplySpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Uri originalUri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Uri fusedUri;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean forceReload;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean depthEffectEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean outlineEffectEnabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final OutlineMaskParams outlineParams;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long resumePositionMs;

    public FusedStageApplySpec() {
        this(null, null, false, null, null, null, null, 127, null);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Boolean getDepthEffectEnabled() {
        return this.depthEffectEnabled;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getForceReload() {
        return this.forceReload;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Uri getFusedUri() {
        return this.fusedUri;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Uri getOriginalUri() {
        return this.originalUri;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Boolean getOutlineEffectEnabled() {
        return this.outlineEffectEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusedStageApplySpec)) {
            return false;
        }
        FusedStageApplySpec fusedStageApplySpec = (FusedStageApplySpec) other;
        return Intrinsics.areEqual(this.originalUri, fusedStageApplySpec.originalUri) && Intrinsics.areEqual(this.fusedUri, fusedStageApplySpec.fusedUri) && this.forceReload == fusedStageApplySpec.forceReload && Intrinsics.areEqual(this.depthEffectEnabled, fusedStageApplySpec.depthEffectEnabled) && Intrinsics.areEqual(this.outlineEffectEnabled, fusedStageApplySpec.outlineEffectEnabled) && Intrinsics.areEqual(this.outlineParams, fusedStageApplySpec.outlineParams) && Intrinsics.areEqual(this.resumePositionMs, fusedStageApplySpec.resumePositionMs);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final OutlineMaskParams getOutlineParams() {
        return this.outlineParams;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final Long getResumePositionMs() {
        return this.resumePositionMs;
    }

    public int hashCode() {
        Uri uri = this.originalUri;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        Uri uri2 = this.fusedUri;
        int iHashCode2 = (((iHashCode + (uri2 == null ? 0 : uri2.hashCode())) * 31) + Boolean.hashCode(this.forceReload)) * 31;
        Boolean bool = this.depthEffectEnabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.outlineEffectEnabled;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        OutlineMaskParams outlineMaskParams = this.outlineParams;
        int iHashCode5 = (iHashCode4 + (outlineMaskParams == null ? 0 : outlineMaskParams.hashCode())) * 31;
        Long l = this.resumePositionMs;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FusedStageApplySpec(originalUri=" + this.originalUri + ", fusedUri=" + this.fusedUri + ", forceReload=" + this.forceReload + ", depthEffectEnabled=" + this.depthEffectEnabled + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ", outlineParams=" + this.outlineParams + ", resumePositionMs=" + this.resumePositionMs + ")";
    }

    public FusedStageApplySpec(@Nullable Uri uri, @Nullable Uri uri2, boolean z, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable OutlineMaskParams outlineMaskParams, @Nullable Long l) {
        this.originalUri = uri;
        this.fusedUri = uri2;
        this.forceReload = z;
        this.depthEffectEnabled = bool;
        this.outlineEffectEnabled = bool2;
        this.outlineParams = outlineMaskParams;
        this.resumePositionMs = l;
    }

    public /* synthetic */ FusedStageApplySpec(Uri uri, Uri uri2, boolean z, Boolean bool, Boolean bool2, OutlineMaskParams outlineMaskParams, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : uri, (i & 2) != 0 ? null : uri2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : bool2, (i & 32) != 0 ? null : outlineMaskParams, (i & 64) != 0 ? null : l);
    }
}
