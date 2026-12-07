package com.heytap.health.insight.singledimen.base;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.ddj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.r51;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/heytap/health/insight/singledimen/base/EmptyViewHolder;", "Lcom/heytap/health/insight/singledimen/base/TrendViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/r51;", "contentLogic", "", "G", "(Lcom/oplus/aiunit/vision/r51;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EmptyViewHolder extends TrendViewHolder {
    public static final int j = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyViewHolder(@NotNull View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.heytap.health.insight.singledimen.base.TrendViewHolder
    public void G(@NotNull r51 contentLogic) {
        Intrinsics.checkNotNullParameter(contentLogic, "contentLogic");
        View view = this.itemView;
        if ((view instanceof ViewGroup) && (contentLogic instanceof ddj)) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).removeAllViews();
            ddj ddjVar = (ddj) contentLogic;
            if (ddjVar.getSingleDimenData().getView().getParent() instanceof ViewGroup) {
                ViewParent parent = ddjVar.getSingleDimenData().getView().getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeAllViews();
            }
            f2b.o("InsightSleepViewHolder", "refreshHolder " + ddjVar.getSingleDimenData().getDataType());
            View view2 = this.itemView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view2).addView(ddjVar.getSingleDimenData().getView());
        }
    }
}
