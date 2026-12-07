package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/arj;", "", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Landroid/view/ViewGroup;", "parentViewGroup", "", "borderStartTime", "borderEndTime", "chartLowestVisibleTime", "chartHighestVisibleTime", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Landroid/view/ViewGroup;JJJJ)V", "Lcom/oplus/aiunit/vision/mqj;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/mqj;", "()Lcom/oplus/aiunit/vision/mqj;", "setSnoreRiskWeekView", "(Lcom/oplus/aiunit/vision/mqj;)V", "snoreRiskWeekView", "Lcom/oplus/aiunit/vision/oqj;", "b", "Lcom/oplus/aiunit/vision/oqj;", "getSnoreTimeWeekView", "()Lcom/oplus/aiunit/vision/oqj;", "setSnoreTimeWeekView", "(Lcom/oplus/aiunit/vision/oqj;)V", "snoreTimeWeekView", "Lcom/oplus/aiunit/vision/noj;", "c", "Lcom/oplus/aiunit/vision/noj;", "getSnoreNumWeekView", "()Lcom/oplus/aiunit/vision/noj;", "setSnoreNumWeekView", "(Lcom/oplus/aiunit/vision/noj;)V", "snoreNumWeekView", "Lcom/oplus/aiunit/vision/fkj;", "d", "Lcom/oplus/aiunit/vision/fkj;", "getSnoreDbWeekView", "()Lcom/oplus/aiunit/vision/fkj;", "setSnoreDbWeekView", "(Lcom/oplus/aiunit/vision/fkj;)V", "snoreDbWeekView", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class arj {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public mqj snoreRiskWeekView;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public oqj snoreTimeWeekView;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public noj snoreNumWeekView;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public fkj snoreDbWeekView;

    public arj(@NotNull BaseFragment fragment, @NotNull ViewGroup parentViewGroup, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parentViewGroup, "parentViewGroup");
        this.snoreRiskWeekView = new mqj(fragment, parentViewGroup, j, j2, j3, j4);
        this.snoreTimeWeekView = new oqj(fragment, parentViewGroup);
        this.snoreNumWeekView = new noj(fragment, parentViewGroup);
        this.snoreDbWeekView = new fkj(fragment, parentViewGroup);
        parentViewGroup.removeAllViews();
        mqj mqjVar = this.snoreRiskWeekView;
        Intrinsics.checkNotNull(mqjVar);
        parentViewGroup.addView(mqjVar.getChildView());
        oqj oqjVar = this.snoreTimeWeekView;
        Intrinsics.checkNotNull(oqjVar);
        parentViewGroup.addView(oqjVar.getChildView());
        noj nojVar = this.snoreNumWeekView;
        Intrinsics.checkNotNull(nojVar);
        parentViewGroup.addView(nojVar.getChildView());
        fkj fkjVar = this.snoreDbWeekView;
        Intrinsics.checkNotNull(fkjVar);
        parentViewGroup.addView(fkjVar.getChildView());
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final mqj getSnoreRiskWeekView() {
        return this.snoreRiskWeekView;
    }
}
