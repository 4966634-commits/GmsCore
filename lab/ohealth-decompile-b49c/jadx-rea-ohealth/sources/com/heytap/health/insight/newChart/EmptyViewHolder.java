package com.heytap.health.insight.newChart;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.InsightNetViewHolder;
import com.oplus.aiunit.vision.m3a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/insight/newChart/EmptyViewHolder;", "Lcom/heytap/health/insight/InsightNetViewHolder;", "Landroid/view/View;", "itemView", "Landroidx/lifecycle/MutableLiveData;", "updateLiveData", "<init>", "(Landroid/view/View;Landroidx/lifecycle/MutableLiveData;)V", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "", "g0", "(Lcom/heytap/health/health/insight/DevSignsData;)V", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EmptyViewHolder extends InsightNetViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyViewHolder(@NotNull View itemView, @NotNull MutableLiveData<InsightNetViewHolder> updateLiveData) {
        super(itemView, updateLiveData);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(updateLiveData, "updateLiveData");
    }

    @Override // com.heytap.health.insight.InsightNetViewHolder
    public void g0(@NotNull DevSignsData devSignsData) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        Z().setText(devSignsData.getAppTitle());
        U().setText(devSignsData.getAppContent());
        m3a.e(this.itemView.getContext(), devSignsData.getIcon(), X());
    }
}
