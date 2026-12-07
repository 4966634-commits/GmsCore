package com.heytap.health.sleep.disturb.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.recyclercard.RecyclerCardController;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.databinding.HealthSleepFragmentDisturbDayBinding;
import com.heytap.health.sleep.disturb.bean.DisturbDayBean;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.ui.DisturbDayFragment;
import com.heytap.health.sleep.disturb.ui.card.RankCard;
import com.heytap.health.sleep.disturb.ui.card.TypeCard;
import com.heytap.health.sleep.disturb.ui.card.a;
import com.heytap.health.sleep.disturb.view.DisturbDayChart;
import com.heytap.health.sleep.disturb.viewmodel.DisturbDayViewModel;
import com.oplus.aiunit.vision.az8;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fd6;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.wv8;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J%\u0010\u001e\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u0006078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020;078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00109R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/heytap/health/sleep/disturb/ui/DisturbDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "F0", "", "Lcom/heytap/health/sleep/disturb/ui/card/a;", "D0", "()Ljava/util/List;", "", "h0", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;", "dataList", "currentItem", "Q0", "(Ljava/util/List;I)V", "dayBean", "P0", "(Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;)V", "Lcom/oplus/aiunit/vision/az8;", "n", "Lcom/oplus/aiunit/vision/az8;", "pageUtils", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "o", "Lcom/heytap/health/base/view/recyclercard/RecyclerCardController;", "controller", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbDayViewModel;", TtmlNode.TAG_P, "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbDayViewModel;", "viewModel", "", "q", "J", "lastBorderStartTime", "", "r", "Z", "isScrolling", "Landroidx/lifecycle/Observer;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/lifecycle/Observer;", "dayBeanListObserver", "Lcom/oplus/aiunit/vision/az8$b;", "t", "pageObserver", "Lcom/heytap/health/sleep/databinding/HealthSleepFragmentDisturbDayBinding;", "u", "Lcom/heytap/health/sleep/databinding/HealthSleepFragmentDisturbDayBinding;", "_binding", "v", "Lcom/heytap/health/sleep/disturb/bean/DisturbDayBean;", "lastRefreshData", "B0", "()Lcom/heytap/health/sleep/databinding/HealthSleepFragmentDisturbDayBinding;", "binding", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbDayFragment.kt\ncom/heytap/health/sleep/disturb/ui/DisturbDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,329:1\n1869#2,2:330\n*S KotlinDebug\n*F\n+ 1 DisturbDayFragment.kt\ncom/heytap/health/sleep/disturb/ui/DisturbDayFragment\n*L\n302#1:330,2\n*E\n"})
/* loaded from: classes11.dex */
public final class DisturbDayFragment extends BaseFragment {
    public static final int x = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public az8 pageUtils;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerCardController controller;

    /* renamed from: p, reason: from kotlin metadata */
    public DisturbDayViewModel viewModel;

    /* renamed from: q, reason: from kotlin metadata */
    public long lastBorderStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isScrolling;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<DisturbDayBean>> dayBeanListObserver = new Observer() { // from class: com.oplus.aiunit.vision.yc6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) throws Resources.NotFoundException {
            DisturbDayFragment.A0(this.i, (List) obj);
        }
    };

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Observer<az8.b> pageObserver = new Observer() { // from class: com.oplus.aiunit.vision.zc6
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            DisturbDayFragment.M0(this.i, (az8.b) obj);
        }
    };

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public HealthSleepFragmentDisturbDayBinding _binding;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public DisturbDayBean lastRefreshData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final void A0(DisturbDayFragment disturbDayFragment, List it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        az8 az8Var = disturbDayFragment.pageUtils;
        if (az8Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
            az8Var = null;
        }
        disturbDayFragment.Q0(it, az8Var.getCurrentItemIndex());
    }

    private final List<a> D0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TypeCard());
        arrayList.add(new RankCard(0L, 0L, 0));
        return arrayList;
    }

    private final void F0() {
        B0().u.m(getContext(), B0().t);
    }

    public static final Unit G0(final DisturbDayFragment disturbDayFragment, Boolean bool) {
        disturbDayFragment.B0().r.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.dd6
            @Override // java.lang.Runnable
            public final void run() {
                DisturbDayFragment.H0(this.i);
            }
        }, 100L);
        return Unit.INSTANCE;
    }

    public static final void H0(DisturbDayFragment disturbDayFragment) {
        disturbDayFragment.B0().m.setVisibility(0);
        disturbDayFragment.B0().r.setVisibility(4);
    }

    public static final void I0(DisturbDayFragment disturbDayFragment, View view) throws Resources.NotFoundException {
        DisturbDayChart disturbDayChart = disturbDayFragment.B0().m;
        disturbDayChart.setCurrentItem(disturbDayChart.getCurrentItem() - 1);
        pqc.a().a("moduleid", 3).a("position1", 1).b();
    }

    public static final void L0(DisturbDayFragment disturbDayFragment, View view) throws Resources.NotFoundException {
        DisturbDayChart disturbDayChart = disturbDayFragment.B0().m;
        disturbDayChart.setCurrentItem(disturbDayChart.getCurrentItem() + 1);
        pqc.a().a("moduleid", 3).a("position1", 2).b();
    }

    public static final void M0(DisturbDayFragment disturbDayFragment, az8.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("DisturbDayFragment", "requestCallback sendStartTimestamp =" + it.sendStartTimestamp + " sendEndTimestamp = " + it.sendEndTimestamp);
        disturbDayFragment.B0().m.setVisibility(4);
        disturbDayFragment.B0().r.setVisibility(0);
        DisturbDayViewModel disturbDayViewModel = disturbDayFragment.viewModel;
        if (disturbDayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbDayViewModel = null;
        }
        disturbDayViewModel.u(it.sendStartTimestamp, it.sendEndTimestamp);
    }

    public final HealthSleepFragmentDisturbDayBinding B0() {
        HealthSleepFragmentDisturbDayBinding healthSleepFragmentDisturbDayBinding = this._binding;
        Intrinsics.checkNotNull(healthSleepFragmentDisturbDayBinding);
        return healthSleepFragmentDisturbDayBinding;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P0(DisturbDayBean dayBean) {
        DisturbDayBean disturbDayBean = this.lastRefreshData;
        if (disturbDayBean != null) {
            Intrinsics.checkNotNull(disturbDayBean);
            if (disturbDayBean.getDataList().size() == dayBean.getDataList().size()) {
                DisturbDayBean disturbDayBean2 = this.lastRefreshData;
                Intrinsics.checkNotNull(disturbDayBean2);
                if (disturbDayBean2.getTypeRankList().size() == dayBean.getTypeRankList().size()) {
                    DisturbDayBean disturbDayBean3 = this.lastRefreshData;
                    Intrinsics.checkNotNull(disturbDayBean3);
                    if (disturbDayBean3.getCurrentDayStartTime() == dayBean.getCurrentDayStartTime()) {
                        f2b.c("DisturbDayFragment", "no need refresh:" + wv8.a.x(dayBean.getCurrentDayStartTime(), "yyyy/MM/dd HH:mm:ss"));
                        return;
                    }
                }
            }
        }
        this.lastRefreshData = dayBean;
        SleepMainData sleepMainData = dayBean.getSleepMainData();
        if (sleepMainData == null || sleepMainData.getTotalSleepTime() <= 0) {
            B0().k.setVisibility(8);
            B0().j.setVisibility(8);
            B0().l.setVisibility(8);
            B0().q.l.setVisibility(8);
        } else if (dayBean.getTypeRankList().isEmpty()) {
            B0().k.setText(getString(R$string.health_sleep_disturb_three_hour_before_sleep));
            B0().k.setVisibility(0);
            B0().j.setVisibility(8);
            B0().l.setText(getString(R$string.health_sleep_disturb_fall_sleep, op9.d(sleepMainData.getSleepInTime(), "HH:mm")));
            B0().l.setVisibility(0);
            B0().q.l.setVisibility(8);
        } else {
            B0().k.setText(getString(R$string.health_sleep_disturb_three_hour_before_sleep));
            B0().k.setVisibility(0);
            B0().j.setText(getString(R$string.health_sleep_disturb_fall_sleep, op9.d(sleepMainData.getSleepInTime(), "HH:mm")));
            B0().j.setVisibility(0);
            B0().l.setText(getString(R$string.health_sleep_disturb_get_up, op9.d(sleepMainData.getSleepOutTime() - 60000, "HH:mm")));
            B0().l.setVisibility(0);
            B0().q.l.setVisibility(0);
            B0().q.m.setText(dayBean.getTypeRankList().get(0).getName());
            B0().q.j.setVisibility(8);
            B0().q.k.setVisibility(8);
            if (dayBean.getTypeRankList().size() > 1) {
                B0().q.j.setVisibility(0);
                B0().q.n.setText(dayBean.getTypeRankList().get(1).getName());
            }
            if (dayBean.getTypeRankList().size() > 2) {
                B0().q.k.setVisibility(0);
                B0().q.o.setText(dayBean.getTypeRankList().get(2).getName());
            }
        }
        long currentDayStartTime = dayBean.getCurrentDayStartTime();
        az8 az8Var = this.pageUtils;
        RecyclerCardController recyclerCardController = null;
        if (az8Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
            az8Var = null;
        }
        if (currentDayStartTime <= az8Var.getBorderStartTime()) {
            B0().o.setVisibility(8);
        } else {
            az8 az8Var2 = this.pageUtils;
            if (az8Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                az8Var2 = null;
            }
            if (az8Var2.getBorderStartTime() != 0) {
                B0().o.setVisibility(0);
            }
        }
        long currentDayEndTime = dayBean.getCurrentDayEndTime();
        az8 az8Var3 = this.pageUtils;
        if (az8Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
            az8Var3 = null;
        }
        if (currentDayEndTime >= az8Var3.getBorderEndTime()) {
            B0().p.setVisibility(8);
        } else {
            az8 az8Var4 = this.pageUtils;
            if (az8Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                az8Var4 = null;
            }
            if (az8Var4.getBorderEndTime() != 0) {
                B0().p.setVisibility(0);
            }
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(dayBean.getCurrentDayStartTime()), zoneIdSystemDefault).getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), zoneIdSystemDefault).getYear()) {
            TextView textView = B0().w;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s, %s", Arrays.copyOf(new Object[]{wv8.a.x(dayBean.getCurrentDayStartTime(), "MMMdd"), vgp.e(dayBean.getCurrentDayStartTime())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        } else {
            TextView textView2 = B0().w;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%s, %s", Arrays.copyOf(new Object[]{wv8.a.x(dayBean.getCurrentDayStartTime(), "yyyMMMd"), vgp.e(dayBean.getCurrentDayStartTime())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }
        List<RankItem> appRankList = dayBean.getAppRankList();
        Intrinsics.checkNotNullExpressionValue(appRankList, "getAppRankList(...)");
        Iterator<T> it = appRankList.iterator();
        int duration = 0;
        while (it.hasNext()) {
            duration += ((RankItem) it.next()).getDuration();
        }
        if (duration > 0) {
            B0().v.setTextSize(1, 14.0f);
            B0().v.setText(fd6.f(duration, 34.0f, 0));
        } else {
            B0().v.setTextSize(1, 20.0f);
            B0().v.setText(getString(com.heytap.health.health_base.R$string.health_base_no_data));
        }
        RecyclerCardController recyclerCardController2 = this.controller;
        if (recyclerCardController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controller");
        } else {
            recyclerCardController = recyclerCardController2;
        }
        for (com.heytap.health.base.view.recyclercard.a aVar : recyclerCardController.k()) {
            if (aVar instanceof TypeCard) {
                List<RankItem> typeRankList = dayBean.getTypeRankList();
                Intrinsics.checkNotNullExpressionValue(typeRankList, "getTypeRankList(...)");
                ((TypeCard) aVar).o(typeRankList);
            } else if (aVar instanceof RankCard) {
                RankCard rankCard = (RankCard) aVar;
                List<RankItem> appRankList2 = dayBean.getAppRankList();
                Intrinsics.checkNotNullExpressionValue(appRankList2, "getAppRankList(...)");
                rankCard.q(appRankList2);
                if (sleepMainData != null) {
                    long jMax = Math.max(h55.q(dayBean.getCurrentDayStartTime()), sleepMainData.getSleepInTime() - 10800000);
                    rankCard.r(jMax - (jMax % 1800000), sleepMainData.getSleepOutTime());
                }
            }
        }
    }

    public final void Q0(List<? extends DisturbDayBean> dataList, int currentItem) throws Resources.NotFoundException {
        B0().m.setData(dataList);
        B0().m.setCurrentItem(currentItem, false);
        P0(dataList.get(currentItem));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sleep_fragment_disturb_day;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() throws Resources.NotFoundException {
        long longExtra = requireActivity().getIntent().getLongExtra("current_day_time", System.currentTimeMillis());
        long longExtra2 = requireActivity().getIntent().getLongExtra("border_start_time", System.currentTimeMillis());
        long longExtra3 = requireActivity().getIntent().getLongExtra("border_end_time", System.currentTimeMillis());
        wv8 wv8Var = wv8.a;
        f2b.o("DisturbDayFragment", wv8Var.q(longExtra, "yyy-MM-dd HH:mm") + "/borderStartTime:" + wv8Var.q(longExtra2, "yyy-MM-dd HH:mm") + "/borderEndTime:" + wv8Var.q(longExtra3, "yyy-MM-dd HH:mm"));
        az8 az8Var = new az8(longExtra2, wv8Var.a(longExtra3));
        this.pageUtils = az8Var;
        az8Var.e().observe(this, this.pageObserver);
        if (System.currentTimeMillis() >= SlicePageUtil.CHART_DETAILS_START_TIME) {
            az8 az8Var2 = this.pageUtils;
            if (az8Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                az8Var2 = null;
            }
            az8Var2.f(longExtra, 10, 0, false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        DisturbDayBean disturbDayBean = new DisturbDayBean();
        long jQ = h55.q(System.currentTimeMillis());
        disturbDayBean.insertEmptyData(GlobalBean.ACCOUNT_INTERVAL_TIME + jQ, jQ + 43200000);
        disturbDayBean.setCurrentDayStartTime(h55.r(System.currentTimeMillis()));
        disturbDayBean.setCurPageTimestamp(disturbDayBean.getCurrentDayStartTime());
        arrayList.add(disturbDayBean);
        B0().o.setVisibility(8);
        B0().p.setVisibility(8);
        Q0(arrayList, 0);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        DisturbDayViewModel disturbDayViewModel = (DisturbDayViewModel) new ViewModelProvider(this).get(DisturbDayViewModel.class);
        this.viewModel = disturbDayViewModel;
        if (disturbDayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disturbDayViewModel = null;
        }
        disturbDayViewModel.v().observe(this, this.dayBeanListObserver);
        B0().m.getUpdateLiveData().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ad6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisturbDayFragment.G0(this.i, (Boolean) obj);
            }
        }));
        B0().m.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.sleep.disturb.ui.DisturbDayFragment.initView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
                if (state == 0) {
                    DisturbDayFragment.this.isScrolling = false;
                } else {
                    if (state != 1) {
                        return;
                    }
                    DisturbDayFragment.this.isScrolling = true;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x00b5  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onPageSelected(int position) {
                az8 az8Var;
                jd6.c("DisturbDayFragment", "onPageSelected " + position);
                DisturbDayBean disturbDayBean = DisturbDayFragment.this.B0().m.getData().get(DisturbDayFragment.this.B0().m.getCurrentItem());
                DisturbDayFragment.this.P0(disturbDayBean);
                if (position == 0 || position == DisturbDayFragment.this.B0().m.getData().size() - 1) {
                    long currentDayEndTime = disturbDayBean.getCurrentDayEndTime();
                    az8 az8Var2 = DisturbDayFragment.this.pageUtils;
                    if (az8Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                        az8Var2 = null;
                    }
                    if (currentDayEndTime < az8Var2.getBorderEndTime()) {
                        long currentDayStartTime = disturbDayBean.getCurrentDayStartTime();
                        az8 az8Var3 = DisturbDayFragment.this.pageUtils;
                        if (az8Var3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                            az8Var3 = null;
                        }
                        if (currentDayStartTime == az8Var3.getBorderStartTime()) {
                            f2b.o("DisturbDayFragment", "the end");
                        } else {
                            az8 az8Var4 = DisturbDayFragment.this.pageUtils;
                            if (az8Var4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                                az8Var4 = null;
                            }
                            if (az8Var4.getLastRequestTime() != disturbDayBean.getCurrentDayStartTime()) {
                                az8 az8Var5 = DisturbDayFragment.this.pageUtils;
                                if (az8Var5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("pageUtils");
                                    az8Var = null;
                                } else {
                                    az8Var = az8Var5;
                                }
                                az8Var.f(disturbDayBean.getCurrentDayStartTime(), 10, 0, true);
                            }
                        }
                    }
                }
                if (DisturbDayFragment.this.isScrolling && DisturbDayFragment.this.lastBorderStartTime > 0) {
                    if (DisturbDayFragment.this.lastBorderStartTime < disturbDayBean.getCurrentDayStartTime()) {
                        pqc.a().a("moduleid", 3).a("position1", 4).b();
                    } else if (DisturbDayFragment.this.lastBorderStartTime > disturbDayBean.getCurrentDayStartTime()) {
                        pqc.a().a("moduleid", 3).a("position1", 3).b();
                    }
                }
                DisturbDayFragment.this.lastBorderStartTime = disturbDayBean.getCurrentDayStartTime();
                DisturbDayFragment.this.isScrolling = false;
            }
        });
        B0().s.setLayoutManager(new LinearLayoutManager(getContext()) { // from class: com.heytap.health.sleep.disturb.ui.DisturbDayFragment.initView.3
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerCardController recyclerCardController = new RecyclerCardController(requireContext(), B0().s);
        this.controller = recyclerCardController;
        recyclerCardController.j(D0());
        B0().o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bd6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                DisturbDayFragment.I0(this.i, view2);
            }
        });
        B0().p.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cd6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Resources.NotFoundException {
                DisturbDayFragment.L0(this.i, view2);
            }
        });
        F0();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = HealthSleepFragmentDisturbDayBinding.c(inflater, container, false);
        LinearLayout root = B0().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
