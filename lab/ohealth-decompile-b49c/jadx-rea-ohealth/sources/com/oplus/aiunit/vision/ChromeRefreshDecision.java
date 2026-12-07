package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpOverlayRefreshPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/p63;", "", "", "stageRebuild", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "plan", "<init>", "(ZLcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "b", "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.p63, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ChromeRefreshDecision {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean stageRebuild;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final VpOverlayRefreshPlan plan;

    public ChromeRefreshDecision(boolean z, @NotNull VpOverlayRefreshPlan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        this.stageRebuild = z;
        this.plan = plan;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final VpOverlayRefreshPlan getPlan() {
        return this.plan;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getStageRebuild() {
        return this.stageRebuild;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChromeRefreshDecision)) {
            return false;
        }
        ChromeRefreshDecision chromeRefreshDecision = (ChromeRefreshDecision) other;
        return this.stageRebuild == chromeRefreshDecision.stageRebuild && Intrinsics.areEqual(this.plan, chromeRefreshDecision.plan);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.stageRebuild) * 31) + this.plan.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChromeRefreshDecision(stageRebuild=" + this.stageRebuild + ", plan=" + this.plan + ")";
    }
}
