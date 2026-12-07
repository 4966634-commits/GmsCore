package com.heytap.health.insight.service;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.CrossAnalysisChart;
import com.heytap.health.core.widget.charts.SignsCombinedChart;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.InsightService;
import com.heytap.health.insight.InsightNetAdapter;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.singledimen.d;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hs9;
import com.oplus.aiunit.vision.is9;
import com.oplus.aiunit.vision.jgi;
import com.oplus.aiunit.vision.lc4;
import com.oplus.aiunit.vision.ovn;
import com.oplus.aiunit.vision.s8a;
import com.oplus.aiunit.vision.ski;
import com.oplus.aiunit.vision.z2b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/insight/InsightService")
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/heytap/health/insight/service/InsightServiceImpl;", "Lcom/heytap/health/health/insight/InsightService;", "<init>", "()V", "", "stillNeedCard", "Lcom/oplus/aiunit/vision/hs9;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "c2", "(I)Lcom/oplus/aiunit/vision/hs9;", "Lcom/oplus/aiunit/vision/is9;", "q0", "()Lcom/oplus/aiunit/vision/is9;", "Landroidx/lifecycle/LiveData;", "y", "()Landroidx/lifecycle/LiveData;", "v0", "", "M3", "", "Lcom/oplus/aiunit/vision/ski;", "eventList", "L1", "(Ljava/util/List;)V", "Lcom/heytap/health/base/base/BaseActivity;", "baseActivity", "W0", "(Lcom/heytap/health/base/base/BaseActivity;)V", "i2", "", "curDayTime", "", "J1", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/health/insight/DevSignsData;", "devSignsData", "Lcom/heytap/health/core/widget/charts/SignsCombinedChart;", "signsChart", "F0", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/core/widget/charts/SignsCombinedChart;)V", "Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;", "crossChart", "d2", "(Lcom/heytap/health/health/insight/DevSignsData;Lcom/heytap/health/core/widget/charts/CrossAnalysisChart;)V", "Lcom/oplus/aiunit/vision/z2b;", "logicType", "T2", "(Lcom/oplus/aiunit/vision/z2b;)V", "", "B", "()Z", "V2", "()I", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightServiceImpl.kt\ncom/heytap/health/insight/service/InsightServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1761#2,3:125\n*S KotlinDebug\n*F\n+ 1 InsightServiceImpl.kt\ncom/heytap/health/insight/service/InsightServiceImpl\n*L\n102#1:125,3\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightServiceImpl implements InsightService {
    @Override // com.heytap.health.health.insight.InsightService
    public boolean B() {
        s8a s8aVar = new s8a();
        List<DevSignsData> listM = InsightDevSync.a.m();
        if ((listM instanceof Collection) && listM.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            if (s8aVar.o((DevSignsData) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void F0(@NotNull DevSignsData devSignsData, @NotNull SignsCombinedChart signsChart) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        Intrinsics.checkNotNullParameter(signsChart, "signsChart");
        new jgi().a(devSignsData, signsChart);
    }

    @Override // com.heytap.health.health.insight.InsightService
    @Nullable
    public Object J1(long j, @NotNull Continuation<? super List<Float>> continuation) {
        return new InsightRepository().H(j, continuation);
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void L1(@NotNull List<? extends ski> eventList) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        d.a.n(eventList);
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void M3() {
        f2b.o("InsightServiceImpl", "startComputeInsightNet");
        InsightDevSync.a.B();
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void T2(@NotNull z2b logicType) {
        Intrinsics.checkNotNullParameter(logicType, "logicType");
        TrackUtil.a.b(logicType);
    }

    @Override // com.heytap.health.health.insight.InsightService
    public int V2() {
        return InsightDevSync.a.m().size();
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void W0(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        f2b.o("InsightServiceImpl", "onMainActivityCreate");
        new InsightBroadcast().f(baseActivity);
    }

    @Override // com.heytap.health.health.insight.InsightService
    @NotNull
    public hs9<RecyclerView.ViewHolder> c2(int stillNeedCard) {
        return new ovn(stillNeedCard);
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void d2(@NotNull DevSignsData devSignsData, @NotNull CrossAnalysisChart crossChart) {
        Intrinsics.checkNotNullParameter(devSignsData, "devSignsData");
        Intrinsics.checkNotNullParameter(crossChart, "crossChart");
        new lc4().c(devSignsData, crossChart);
    }

    @Override // com.heytap.health.health.insight.InsightService
    public void i2() {
        f2b.o("InsightServiceImpl", "preloadData");
        d.a.k();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.health.insight.InsightService
    @NotNull
    public is9<RecyclerView.ViewHolder> q0() {
        return new InsightNetAdapter();
    }

    @Override // com.heytap.health.health.insight.InsightService
    @NotNull
    public LiveData<Integer> v0() {
        return d.a.i();
    }

    @Override // com.heytap.health.health.insight.InsightService
    @NotNull
    public LiveData<?> y() {
        return InsightDevSync.a.t();
    }
}
