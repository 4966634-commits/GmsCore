package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/cof;", "", "", "scrimAlpha", "collapsedContentAlpha", "expandedContentAlpha", "collapsedContentOffsetDp", "expandedContentOffsetDp", "<init>", "(FFFFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "e", "()F", "b", "c", "d", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.cof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeControlPanelVisualSpec {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float scrimAlpha;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float collapsedContentAlpha;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float expandedContentAlpha;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float collapsedContentOffsetDp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float expandedContentOffsetDp;

    public RealtimeControlPanelVisualSpec(float f, float f2, float f3, float f4, float f5) {
        this.scrimAlpha = f;
        this.collapsedContentAlpha = f2;
        this.expandedContentAlpha = f3;
        this.collapsedContentOffsetDp = f4;
        this.expandedContentOffsetDp = f5;
    }

    /* renamed from: a, reason: from getter */
    public final float getCollapsedContentAlpha() {
        return this.collapsedContentAlpha;
    }

    /* renamed from: b, reason: from getter */
    public final float getCollapsedContentOffsetDp() {
        return this.collapsedContentOffsetDp;
    }

    /* renamed from: c, reason: from getter */
    public final float getExpandedContentAlpha() {
        return this.expandedContentAlpha;
    }

    /* renamed from: d, reason: from getter */
    public final float getExpandedContentOffsetDp() {
        return this.expandedContentOffsetDp;
    }

    /* renamed from: e, reason: from getter */
    public final float getScrimAlpha() {
        return this.scrimAlpha;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeControlPanelVisualSpec)) {
            return false;
        }
        RealtimeControlPanelVisualSpec realtimeControlPanelVisualSpec = (RealtimeControlPanelVisualSpec) other;
        return Float.compare(this.scrimAlpha, realtimeControlPanelVisualSpec.scrimAlpha) == 0 && Float.compare(this.collapsedContentAlpha, realtimeControlPanelVisualSpec.collapsedContentAlpha) == 0 && Float.compare(this.expandedContentAlpha, realtimeControlPanelVisualSpec.expandedContentAlpha) == 0 && Float.compare(this.collapsedContentOffsetDp, realtimeControlPanelVisualSpec.collapsedContentOffsetDp) == 0 && Float.compare(this.expandedContentOffsetDp, realtimeControlPanelVisualSpec.expandedContentOffsetDp) == 0;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.scrimAlpha) * 31) + Float.hashCode(this.collapsedContentAlpha)) * 31) + Float.hashCode(this.expandedContentAlpha)) * 31) + Float.hashCode(this.collapsedContentOffsetDp)) * 31) + Float.hashCode(this.expandedContentOffsetDp);
    }

    @NotNull
    public String toString() {
        return "RealtimeControlPanelVisualSpec(scrimAlpha=" + this.scrimAlpha + ", collapsedContentAlpha=" + this.collapsedContentAlpha + ", expandedContentAlpha=" + this.expandedContentAlpha + ", collapsedContentOffsetDp=" + this.collapsedContentOffsetDp + ", expandedContentOffsetDp=" + this.expandedContentOffsetDp + ")";
    }
}
