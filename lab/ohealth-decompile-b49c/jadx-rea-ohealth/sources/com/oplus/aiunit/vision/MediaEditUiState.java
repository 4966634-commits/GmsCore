package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0088\u0001\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b#\u0010*R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010(\u001a\u0004\b%\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010,\u001a\u0004\b'\u0010-R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b!\u0010*R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b+\u0010*¨\u0006."}, d2 = {"Lcom/oplus/aiunit/vision/mob;", "", "", "supportsDof", "supportsCutout", "supportsStroke", "supportsImageMatting", "supportsVideoMatting", "strokeEnabled", "dofState", "dofUserPrefer", "Lcom/oplus/aiunit/vision/xsb;", "stroke", "cutoutPanelVisible", "strokePanelVisible", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZZLcom/oplus/aiunit/vision/xsb;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ZZZLcom/oplus/aiunit/vision/xsb;ZZ)Lcom/oplus/aiunit/vision/mob;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/Boolean;", "b", CmcdData.STREAMING_FORMAT_HLS, "c", "k", "d", "j", "e", CmcdData.STREAM_TYPE_LIVE, "f", "Z", "getStrokeEnabled", "()Z", "g", "Lcom/oplus/aiunit/vision/xsb;", "()Lcom/oplus/aiunit/vision/xsb;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mob, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MediaEditUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsDof;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsCutout;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsStroke;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsImageMatting;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Boolean supportsVideoMatting;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean strokeEnabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean dofState;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean dofUserPrefer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final MediaStrokeBean stroke;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean cutoutPanelVisible;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean strokePanelVisible;

    public MediaEditUiState() {
        this(null, null, null, null, null, false, false, false, null, false, false, 2047, null);
    }

    public static /* synthetic */ MediaEditUiState b(MediaEditUiState mediaEditUiState, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, boolean z, boolean z2, boolean z3, MediaStrokeBean mediaStrokeBean, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = mediaEditUiState.supportsDof;
        }
        if ((i & 2) != 0) {
            bool2 = mediaEditUiState.supportsCutout;
        }
        if ((i & 4) != 0) {
            bool3 = mediaEditUiState.supportsStroke;
        }
        if ((i & 8) != 0) {
            bool4 = mediaEditUiState.supportsImageMatting;
        }
        if ((i & 16) != 0) {
            bool5 = mediaEditUiState.supportsVideoMatting;
        }
        if ((i & 32) != 0) {
            z = mediaEditUiState.strokeEnabled;
        }
        if ((i & 64) != 0) {
            z2 = mediaEditUiState.dofState;
        }
        if ((i & 128) != 0) {
            z3 = mediaEditUiState.dofUserPrefer;
        }
        if ((i & 256) != 0) {
            mediaStrokeBean = mediaEditUiState.stroke;
        }
        if ((i & 512) != 0) {
            z4 = mediaEditUiState.cutoutPanelVisible;
        }
        if ((i & 1024) != 0) {
            z5 = mediaEditUiState.strokePanelVisible;
        }
        boolean z6 = z4;
        boolean z7 = z5;
        boolean z8 = z3;
        MediaStrokeBean mediaStrokeBean2 = mediaStrokeBean;
        boolean z9 = z;
        boolean z10 = z2;
        Boolean bool6 = bool5;
        Boolean bool7 = bool3;
        return mediaEditUiState.a(bool, bool2, bool7, bool4, bool6, z9, z10, z8, mediaStrokeBean2, z6, z7);
    }

    @NotNull
    public final MediaEditUiState a(@Nullable Boolean supportsDof, @Nullable Boolean supportsCutout, @Nullable Boolean supportsStroke, @Nullable Boolean supportsImageMatting, @Nullable Boolean supportsVideoMatting, boolean strokeEnabled, boolean dofState, boolean dofUserPrefer, @NotNull MediaStrokeBean stroke, boolean cutoutPanelVisible, boolean strokePanelVisible) {
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        return new MediaEditUiState(supportsDof, supportsCutout, supportsStroke, supportsImageMatting, supportsVideoMatting, strokeEnabled, dofState, dofUserPrefer, stroke, cutoutPanelVisible, strokePanelVisible);
    }

    /* renamed from: c, reason: from getter */
    public final boolean getCutoutPanelVisible() {
        return this.cutoutPanelVisible;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getDofState() {
        return this.dofState;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getDofUserPrefer() {
        return this.dofUserPrefer;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaEditUiState)) {
            return false;
        }
        MediaEditUiState mediaEditUiState = (MediaEditUiState) other;
        return Intrinsics.areEqual(this.supportsDof, mediaEditUiState.supportsDof) && Intrinsics.areEqual(this.supportsCutout, mediaEditUiState.supportsCutout) && Intrinsics.areEqual(this.supportsStroke, mediaEditUiState.supportsStroke) && Intrinsics.areEqual(this.supportsImageMatting, mediaEditUiState.supportsImageMatting) && Intrinsics.areEqual(this.supportsVideoMatting, mediaEditUiState.supportsVideoMatting) && this.strokeEnabled == mediaEditUiState.strokeEnabled && this.dofState == mediaEditUiState.dofState && this.dofUserPrefer == mediaEditUiState.dofUserPrefer && Intrinsics.areEqual(this.stroke, mediaEditUiState.stroke) && this.cutoutPanelVisible == mediaEditUiState.cutoutPanelVisible && this.strokePanelVisible == mediaEditUiState.strokePanelVisible;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final MediaStrokeBean getStroke() {
        return this.stroke;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getStrokePanelVisible() {
        return this.strokePanelVisible;
    }

    @Nullable
    /* renamed from: h, reason: from getter */
    public final Boolean getSupportsCutout() {
        return this.supportsCutout;
    }

    public int hashCode() {
        Boolean bool = this.supportsDof;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.supportsCutout;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.supportsStroke;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.supportsImageMatting;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.supportsVideoMatting;
        return ((((((((((((iHashCode4 + (bool5 != null ? bool5.hashCode() : 0)) * 31) + Boolean.hashCode(this.strokeEnabled)) * 31) + Boolean.hashCode(this.dofState)) * 31) + Boolean.hashCode(this.dofUserPrefer)) * 31) + this.stroke.hashCode()) * 31) + Boolean.hashCode(this.cutoutPanelVisible)) * 31) + Boolean.hashCode(this.strokePanelVisible);
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final Boolean getSupportsDof() {
        return this.supportsDof;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Boolean getSupportsImageMatting() {
        return this.supportsImageMatting;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Boolean getSupportsStroke() {
        return this.supportsStroke;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final Boolean getSupportsVideoMatting() {
        return this.supportsVideoMatting;
    }

    @NotNull
    public String toString() {
        return "MediaEditUiState(supportsDof=" + this.supportsDof + ", supportsCutout=" + this.supportsCutout + ", supportsStroke=" + this.supportsStroke + ", supportsImageMatting=" + this.supportsImageMatting + ", supportsVideoMatting=" + this.supportsVideoMatting + ", strokeEnabled=" + this.strokeEnabled + ", dofState=" + this.dofState + ", dofUserPrefer=" + this.dofUserPrefer + ", stroke=" + this.stroke + ", cutoutPanelVisible=" + this.cutoutPanelVisible + ", strokePanelVisible=" + this.strokePanelVisible + ")";
    }

    public MediaEditUiState(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, boolean z, boolean z2, boolean z3, @NotNull MediaStrokeBean stroke, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        this.supportsDof = bool;
        this.supportsCutout = bool2;
        this.supportsStroke = bool3;
        this.supportsImageMatting = bool4;
        this.supportsVideoMatting = bool5;
        this.strokeEnabled = z;
        this.dofState = z2;
        this.dofUserPrefer = z3;
        this.stroke = stroke;
        this.cutoutPanelVisible = z4;
        this.strokePanelVisible = z5;
    }

    public /* synthetic */ MediaEditUiState(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, boolean z, boolean z2, boolean z3, MediaStrokeBean mediaStrokeBean, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2, (i & 4) != 0 ? Boolean.FALSE : bool3, (i & 8) != 0 ? null : bool4, (i & 16) == 0 ? bool5 : null, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? new MediaStrokeBean(null, false, null, 7, null) : mediaStrokeBean, (i & 512) != 0 ? false : z4, (i & 1024) != 0 ? false : z5);
    }
}
