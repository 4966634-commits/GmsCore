package com.heytap.health.health.insight;

import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.CrossAnalysisChart;
import com.heytap.health.core.widget.charts.SignsCombinedChart;
import com.oplus.aiunit.vision.hs9;
import com.oplus.aiunit.vision.is9;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.z2b;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH&¢\u0006\u0004\b\u001b\u0010\u0011J\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH&¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00122\u0006\u0010'\u001a\u00020&H¦@¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0002H&¢\u0006\u0004\b2\u00103¨\u00064À\u0006\u0003"}, d2 = {"Lcom/heytap/health/health/insight/InsightService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "", "stillNeedCard", "Lcom/oplus/aiunit/vision/hs9;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "c2", "(I)Lcom/oplus/aiunit/vision/hs9;", "Lcom/oplus/aiunit/vision/is9;", "q0", "()Lcom/oplus/aiunit/vision/is9;", "Landroidx/lifecycle/LiveData;", "y", "()Landroidx/lifecycle/LiveData;", "v0", "", "M3", "()V", "", "Lcom/oplus/aiunit/vision/ski;", "eventList", "L1", "(Ljava/util/List;)V", "Lcom/heytap/health/base/base/BaseActivity;", "baseActivity", "W0", "(Lcom/heytap/health/base/base/BaseActivity;)V", "i2", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", "signsChart", "F0", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/core/widget/charts/SignsCombinedChart;)V", "Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;", "crossChart", "d2", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;)V", "", "curDayTime", "", "J1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/z2b;", "logicType", "T2", "(Lcom/oplus/aiunit/vision/z2b;)V", "", "B", "()Z", "V2", "()I", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface InsightService extends IProvider {
    boolean B();

    void F0(@NotNull DevSignsData devSignsData, @NotNull SignsCombinedChart signsChart);

    @Nullable
    Object J1(long j, @NotNull Continuation<? super List<Float>> continuation);

    void L1(@NotNull List<? extends ski> eventList);

    void M3();

    void T2(@NotNull z2b logicType);

    int V2();

    void W0(@NotNull BaseActivity baseActivity);

    @NotNull
    hs9<RecyclerView.ViewHolder> c2(int stillNeedCard);

    void d2(@NotNull DevSignsData devSignsData, @NotNull CrossAnalysisChart crossChart);

    void i2();

    @NotNull
    is9<RecyclerView.ViewHolder> q0();

    @NotNull
    LiveData<Integer> v0();

    @NotNull
    LiveData<?> y();
}
