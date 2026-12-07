package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010$\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001d¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/n63;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "id", "", "present", "bind", "export", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "track", "", "layerZ", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;ZZZLcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "c", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", "b", "Z", "f", "()Z", "d", "e", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "g", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "I", "includeInExport", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.n63, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ChromeDecision {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PackLayerComponentId id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean present;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean bind;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean export;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final DepthOverlayExportTrack track;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int layerZ;

    public ChromeDecision(@NotNull PackLayerComponentId id, boolean z, boolean z2, boolean z3, @NotNull DepthOverlayExportTrack track, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(track, "track");
        this.id = id;
        this.present = z;
        this.bind = z2;
        this.export = z3;
        this.track = track;
        this.layerZ = i;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getBind() {
        return this.bind;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getExport() {
        return this.export;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PackLayerComponentId getId() {
        return this.id;
    }

    public final boolean d() {
        return this.track != DepthOverlayExportTrack.PREVIEW_ONLY;
    }

    /* renamed from: e, reason: from getter */
    public final int getLayerZ() {
        return this.layerZ;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChromeDecision)) {
            return false;
        }
        ChromeDecision chromeDecision = (ChromeDecision) other;
        return this.id == chromeDecision.id && this.present == chromeDecision.present && this.bind == chromeDecision.bind && this.export == chromeDecision.export && this.track == chromeDecision.track && this.layerZ == chromeDecision.layerZ;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getPresent() {
        return this.present;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DepthOverlayExportTrack getTrack() {
        return this.track;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + Boolean.hashCode(this.present)) * 31) + Boolean.hashCode(this.bind)) * 31) + Boolean.hashCode(this.export)) * 31) + this.track.hashCode()) * 31) + Integer.hashCode(this.layerZ);
    }

    @NotNull
    public String toString() {
        return "ChromeDecision(id=" + this.id + ", present=" + this.present + ", bind=" + this.bind + ", export=" + this.export + ", track=" + this.track + ", layerZ=" + this.layerZ + ")";
    }
}
