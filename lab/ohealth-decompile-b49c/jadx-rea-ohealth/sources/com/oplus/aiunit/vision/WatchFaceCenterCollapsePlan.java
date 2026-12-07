package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/eto;", "", "", "visibleCommonCount", "", "showToggle", "expanded", "includeHistory", "<init>", "(IZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "Z", "c", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.eto, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class WatchFaceCenterCollapsePlan {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @JvmField
    public final int visibleCommonCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @JvmField
    public final boolean showToggle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @JvmField
    public final boolean expanded;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @JvmField
    public final boolean includeHistory;

    public WatchFaceCenterCollapsePlan(int i, boolean z, boolean z2, boolean z3) {
        this.visibleCommonCount = i;
        this.showToggle = z;
        this.expanded = z2;
        this.includeHistory = z3;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceCenterCollapsePlan)) {
            return false;
        }
        WatchFaceCenterCollapsePlan watchFaceCenterCollapsePlan = (WatchFaceCenterCollapsePlan) other;
        return this.visibleCommonCount == watchFaceCenterCollapsePlan.visibleCommonCount && this.showToggle == watchFaceCenterCollapsePlan.showToggle && this.expanded == watchFaceCenterCollapsePlan.expanded && this.includeHistory == watchFaceCenterCollapsePlan.includeHistory;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.visibleCommonCount) * 31) + Boolean.hashCode(this.showToggle)) * 31) + Boolean.hashCode(this.expanded)) * 31) + Boolean.hashCode(this.includeHistory);
    }

    @NotNull
    public String toString() {
        return "WatchFaceCenterCollapsePlan(visibleCommonCount=" + this.visibleCommonCount + ", showToggle=" + this.showToggle + ", expanded=" + this.expanded + ", includeHistory=" + this.includeHistory + ")";
    }
}
