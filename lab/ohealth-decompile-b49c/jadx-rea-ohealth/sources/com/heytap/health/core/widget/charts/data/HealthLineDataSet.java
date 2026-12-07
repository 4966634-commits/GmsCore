package com.heytap.health.core.widget.charts.data;

import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/HealthLineDataSet;", "Lcom/github/mikephil/charting/data/LineDataSet;", "yEntryList", "", "Lcom/github/mikephil/charting/data/Entry;", "label", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "animationEnable", "", "getAnimationEnable", "()Z", "setAnimationEnable", "(Z)V", "animationFadeOut", "getAnimationFadeOut", "setAnimationFadeOut", "isDrawOuterCircleEnabled", "setDrawOuterCircleEnabled", "outerCircleHoleRadius", "", "getOuterCircleHoleRadius", "()F", "setOuterCircleHoleRadius", "(F)V", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthLineDataSet extends LineDataSet {
    private boolean animationEnable;
    private boolean animationFadeOut;
    private boolean isDrawOuterCircleEnabled;
    private float outerCircleHoleRadius;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthLineDataSet(@NotNull List<Entry> yEntryList, @NotNull String label) {
        super(yEntryList, label);
        Intrinsics.checkNotNullParameter(yEntryList, "yEntryList");
        Intrinsics.checkNotNullParameter(label, "label");
        this.outerCircleHoleRadius = 12.0f;
    }

    public final boolean getAnimationEnable() {
        return this.animationEnable;
    }

    public final boolean getAnimationFadeOut() {
        return this.animationFadeOut;
    }

    public final float getOuterCircleHoleRadius() {
        return this.outerCircleHoleRadius;
    }

    /* renamed from: isDrawOuterCircleEnabled, reason: from getter */
    public final boolean getIsDrawOuterCircleEnabled() {
        return this.isDrawOuterCircleEnabled;
    }

    public final void setAnimationEnable(boolean z) {
        this.animationEnable = z;
    }

    public final void setAnimationFadeOut(boolean z) {
        this.animationFadeOut = z;
    }

    public final void setDrawOuterCircleEnabled(boolean z) {
        this.isDrawOuterCircleEnabled = z;
    }

    public final void setOuterCircleHoleRadius(float f) {
        this.outerCircleHoleRadius = f;
    }
}
