package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.sleep.snore.day.view.SnoreDayViewPageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/uij;", "", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Landroid/view/ViewGroup;", "parentViewGroup", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;)V", "Lcom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView;", "()Lcom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView;", "setSnoreDayViewPageView", "(Lcom/heytap/health/sleep/snore/day/view/SnoreDayViewPageView;)V", "snoreDayViewPageView", "Lcom/oplus/aiunit/vision/fij;", "b", "Lcom/oplus/aiunit/vision/fij;", "getSnoreAnalyzeView", "()Lcom/oplus/aiunit/vision/fij;", "setSnoreAnalyzeView", "(Lcom/oplus/aiunit/vision/fij;)V", "snoreAnalyzeView", "Lcom/oplus/aiunit/vision/ndj;", "c", "Lcom/oplus/aiunit/vision/ndj;", "getSleepSpo2AnalyzeView", "()Lcom/oplus/aiunit/vision/ndj;", "setSleepSpo2AnalyzeView", "(Lcom/oplus/aiunit/vision/ndj;)V", "sleepSpo2AnalyzeView", "Lcom/oplus/aiunit/vision/vmj;", "d", "Lcom/oplus/aiunit/vision/vmj;", "getSnoreFrgView", "()Lcom/oplus/aiunit/vision/vmj;", "setSnoreFrgView", "(Lcom/oplus/aiunit/vision/vmj;)V", "snoreFrgView", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class uij {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public SnoreDayViewPageView snoreDayViewPageView;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public fij snoreAnalyzeView;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ndj sleepSpo2AnalyzeView;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public vmj snoreFrgView;

    public uij(@NotNull BaseFragment fragment, @NotNull ViewGroup parentViewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parentViewGroup, "parentViewGroup");
        this.snoreDayViewPageView = new SnoreDayViewPageView(fragment, parentViewGroup);
        this.snoreAnalyzeView = new fij(fragment, parentViewGroup);
        this.snoreFrgView = new vmj(fragment, parentViewGroup);
        this.sleepSpo2AnalyzeView = new ndj(fragment, parentViewGroup);
        View viewInflate = fragment.getLayoutInflater().inflate(com.heytap.health.sleep.R$layout.health_sleep_snore_day_law_tip, (ViewGroup) null);
        parentViewGroup.removeAllViews();
        SnoreDayViewPageView snoreDayViewPageView = this.snoreDayViewPageView;
        Intrinsics.checkNotNull(snoreDayViewPageView);
        parentViewGroup.addView(snoreDayViewPageView.getChildView());
        fij fijVar = this.snoreAnalyzeView;
        Intrinsics.checkNotNull(fijVar);
        parentViewGroup.addView(fijVar.getChildView());
        vmj vmjVar = this.snoreFrgView;
        Intrinsics.checkNotNull(vmjVar);
        parentViewGroup.addView(vmjVar.getChildView());
        ndj ndjVar = this.sleepSpo2AnalyzeView;
        Intrinsics.checkNotNull(ndjVar);
        parentViewGroup.addView(ndjVar.getChildView());
        parentViewGroup.addView(viewInflate);
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final SnoreDayViewPageView getSnoreDayViewPageView() {
        return this.snoreDayViewPageView;
    }
}
