package com.heytap.health.menstrual_period.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.BounceNestedScrollView;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.base.view.OnPageChangeCallback;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.adapter.MenstrualMonthAdapter;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.ui.MenstrualDetailActivity;
import com.heytap.health.menstrual_period.ui.fragment.MenstrualCalendarFragment;
import com.heytap.health.menstrual_period.view.compose.CycleAnalysisListKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.mo5;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.win;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0003R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010%\u001a\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010%\u001a\u0004\bI\u0010J¨\u0006Q²\u0006\u0014\u0010P\u001a\n O*\u0004\u0018\u00010N0N8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/fragment/MenstrualCalendarFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "parseIntent", "T0", "(Landroidx/compose/runtime/Composer;I)V", "", "reason", "p2", "(Ljava/lang/String;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewpager2", "B1", "(Landroidx/viewpager2/widget/ViewPager2;)V", "S1", "U1", "", "h0", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "Y1", "initData", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "n", "Lkotlin/Lazy;", "k1", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "o", "getSymptomViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", TtmlNode.TAG_P, "n1", "()Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "historyAnalysisViewModel", "Ljava/time/LocalDate;", "q", "Ljava/time/LocalDate;", "jumpDate", "Lcom/oplus/aiunit/vision/dsn;", "r", "o1", "()Lcom/oplus/aiunit/vision/dsn;", "trackUtil", "Lcom/heytap/health/base/view/BounceNestedScrollView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/BounceNestedScrollView;", "bounceScrollView", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "t", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "scrollTopLine", "u", "Landroidx/viewpager2/widget/ViewPager2;", "monthViewPager", "Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "v", "q1", "()Lcom/heytap/health/menstrual_period/adapter/MenstrualMonthAdapter;", "vpAdapter", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "kotlin.jvm.PlatformType", "uiStateValue", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCalendarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCalendarFragment.kt\ncom/heytap/health/menstrual_period/ui/fragment/MenstrualCalendarFragment\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,477:1\n77#2:478\n154#3:479\n74#4,6:480\n80#4:514\n74#4,6:515\n80#4:549\n84#4:572\n84#4:589\n78#5,11:486\n78#5,11:521\n91#5:571\n91#5:588\n456#6,8:497\n464#6,3:511\n456#6,8:532\n464#6,3:546\n467#6,3:568\n467#6,3:585\n3737#7,6:505\n3737#7,6:540\n1225#8,6:550\n1225#8,6:556\n1225#8,6:562\n1225#8,6:573\n1225#8,6:579\n1225#8,6:590\n1225#8,6:596\n1225#8,6:602\n81#9:608\n*S KotlinDebug\n*F\n+ 1 MenstrualCalendarFragment.kt\ncom/heytap/health/menstrual_period/ui/fragment/MenstrualCalendarFragment\n*L\n275#1:478\n286#1:479\n282#1:480,6\n282#1:514\n288#1:515,6\n288#1:549\n288#1:572\n282#1:589\n282#1:486,11\n288#1:521,11\n288#1:571\n282#1:588\n282#1:497,8\n282#1:511,3\n288#1:532,8\n288#1:546,3\n288#1:568,3\n282#1:585,3\n282#1:505,6\n288#1:540,6\n293#1:550,6\n299#1:556,6\n309#1:562,6\n320#1:573,6\n324#1:579,6\n198#1:590,6\n199#1:596,6\n200#1:602,6\n276#1:608\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualCalendarFragment extends BaseFragment {
    public static final int x = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.eub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFragment.j1(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFragment.s2(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy historyAnalysisViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wub
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCalendarFragment.r1(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public LocalDate jumpDate;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackUtil;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public BounceNestedScrollView bounceScrollView;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public CommonScrollTopLineView scrollTopLine;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public ViewPager2 monthViewPager;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy vpAdapter;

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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/menstrual_period/ui/fragment/MenstrualCalendarFragment$c", "Lcom/heytap/health/base/view/calendar/a$c;", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements a.c {
        public c() {
        }

        @Override // com.heytap.health.base.view.calendar.a.c
        public void a(LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            f2b.o("MenstrualCalendarFrg", "onClickMonthDate:" + date);
            MenstrualCalendarFragment.this.o1().i(date);
            MenstrualCalendarFragment.this.k1().M0(date);
            MenstrualCalendarFragment.this.getSymptomViewModel().W(date);
            MenstrualCalendarFragment.this.k1().I0(date);
        }
    }

    public MenstrualCalendarFragment() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.jumpDate = localDateNow;
        this.trackUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xub
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualCalendarFragment.t2();
            }
        });
        this.vpAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yub
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualCalendarFragment.w2(this.i);
            }
        });
    }

    public static final Unit A1(MenstrualCalendarFragment menstrualCalendarFragment, Boolean bool) {
        f2b.o("MenstrualCalendarFrg", "from CycleDeviceApi symptomChangeLiveData");
        menstrualCalendarFragment.getSymptomViewModel().S();
        return Unit.INSTANCE;
    }

    private final void B1(final ViewPager2 viewpager2) {
        this.monthViewPager = viewpager2;
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            f2b.o("MenstrualCalendarFrg", "initVp2: rtl language, force month viewpager to LTR");
            viewpager2.setLayoutDirection(0);
        }
        viewpager2.setOffscreenPageLimit(1);
        viewpager2.setAdapter(q1());
        viewpager2.setOrientation(0);
        LocalDate localDateU = k1().U();
        int iZ = q1().z(localDateU);
        f2b.o("MenstrualCalendarFrg", "initVp2: initialDate=" + localDateU + ", initialPosition=" + iZ);
        viewpager2.setCurrentItem(iZ, false);
        viewpager2.registerOnPageChangeCallback(new OnPageChangeCallback(this) { // from class: com.heytap.health.menstrual_period.ui.fragment.MenstrualCalendarFragment$initVp2$1
            public final /* synthetic */ MenstrualCalendarFragment k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this.j);
                this.k = this;
            }

            @Override // com.heytap.health.base.view.OnPageChangeCallback
            public void a(int position, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder beforeViewHolder, RecyclerView.ViewHolder afterViewHolder) {
                LocalDate localDateS = this.k.q1().s(position);
                f2b.o("MenstrualCalendarFrg", "onPageSelected " + position + ", relativeMonth:" + localDateS + ", cycleCurDate:" + this.k.k1().U());
                Integer value = this.k.k1().q0().getValue();
                if (value != null && Math.abs(value.intValue() - position) > 1) {
                    f2b.v("MenstrualCalendarFrg", "onPageSelected unexpected jump to " + position + ", restore expectedPos:" + value);
                    this.j.setCurrentItem(value.intValue(), false);
                    return;
                }
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                if (z45.j(localDateS, localDateNow)) {
                    localDateS = LocalDate.now();
                }
                Intrinsics.checkNotNull(localDateS);
                if (z45.j(localDateS, this.k.k1().U())) {
                    return;
                }
                this.k.k1().M0(localDateS);
                this.k.getSymptomViewModel().W(localDateS);
                this.k.k1().I0(localDateS);
            }
        });
        viewpager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.sub
            @Override // java.lang.Runnable
            public final void run() {
                MenstrualCalendarFragment.C1(this.i);
            }
        });
        f2b.o("MenstrualCalendarFrg", "set vp2 relative data, isMainThread:" + Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper()));
        k1().q0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.tub
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.L1(viewpager2, (Integer) obj);
            }
        }));
        k1().Y().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.uub
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.N1(this.i, viewpager2, (CycleViewModel.CycleDate) obj);
            }
        }));
    }

    public static final void C1(MenstrualCalendarFragment menstrualCalendarFragment) {
        menstrualCalendarFragment.p2("initPostLayout");
    }

    public static final Unit L1(ViewPager2 viewPager2, Integer num) {
        f2b.o("MenstrualCalendarFrg", "vpPosLiveData changed:" + num + ", currentItem:" + viewPager2.getCurrentItem());
        int currentItem = viewPager2.getCurrentItem();
        if (num == null || num.intValue() != currentItem) {
            Intrinsics.checkNotNull(num);
            viewPager2.setCurrentItem(num.intValue(), false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit N1(final MenstrualCalendarFragment menstrualCalendarFragment, ViewPager2 viewPager2, final CycleViewModel.CycleDate cycleDate) {
        f2b.o("MenstrualCalendarFrg", "cycleCurDateLiveData changed:" + cycleDate);
        final int iZ = menstrualCalendarFragment.q1().z(cycleDate.getLocalDate());
        viewPager2.post(new Runnable() { // from class: com.oplus.aiunit.vision.vub
            @Override // java.lang.Runnable
            public final void run() {
                MenstrualCalendarFragment.R1(this.i, iZ, cycleDate);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void R1(MenstrualCalendarFragment menstrualCalendarFragment, int i, CycleViewModel.CycleDate cycleDate) {
        menstrualCalendarFragment.q1().notifyItemChanged(i, CollectionsKt.listOf(Integer.valueOf(MenstrualMonthAdapter.Event.SELECTED.getType()), CollectionsKt.listOf(cycleDate.getLocalDate())));
    }

    private final void S1() {
        Integer value = k1().q0().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) - 1;
        f2b.o("MenstrualCalendarFrg", "onClickLastBtn: goingItem=" + iIntValue);
        if (iIntValue >= 0) {
            k1().q0().setValue(Integer.valueOf(iIntValue));
        }
    }

    public static final NearUIConfig.Status U0(State<? extends NearUIConfig.Status> state) {
        return state.getValue();
    }

    private final void U1() {
        Integer value = k1().q0().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) + 1;
        f2b.o("MenstrualCalendarFrg", "onClickNextBtn: goingItem=" + iIntValue);
        if (iIntValue < q1().getJ()) {
            k1().q0().setValue(Integer.valueOf(iIntValue));
        }
    }

    public static final Unit V0(MenstrualCalendarFragment menstrualCalendarFragment) {
        menstrualCalendarFragment.Y1();
        return Unit.INSTANCE;
    }

    public static final ViewPager2 W0(MenstrualCalendarFragment menstrualCalendarFragment, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewPager2 viewPager2 = new ViewPager2(menstrualCalendarFragment.requireActivity());
        viewPager2.setLayoutParams(new ViewGroup.LayoutParams(-1, w0h.b(bra.j() ? 396.0f : 372.0f)));
        viewPager2.setNestedScrollingEnabled(false);
        menstrualCalendarFragment.B1(viewPager2);
        return viewPager2;
    }

    public static final Unit X0(boolean z, ViewPager2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit X1(MenstrualCalendarFragment menstrualCalendarFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065186385, i, -1, "com.heytap.health.menstrual_period.ui.fragment.MenstrualCalendarFragment.onCreateView.<anonymous>.<anonymous> (MenstrualCalendarFragment.kt:149)");
            }
            menstrualCalendarFragment.T0(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z0(MenstrualCalendarFragment menstrualCalendarFragment, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<unused var>");
        f2b.o("MenstrualCalendarFrg", "go to SymptomDetail");
        FragmentActivity fragmentActivityRequireActivity = menstrualCalendarFragment.requireActivity();
        MenstrualDetailActivity menstrualDetailActivity = fragmentActivityRequireActivity instanceof MenstrualDetailActivity ? (MenstrualDetailActivity) fragmentActivityRequireActivity : null;
        if (menstrualDetailActivity != null) {
            menstrualDetailActivity.Ea();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Z1(final MenstrualCalendarFragment menstrualCalendarFragment, final MenstrualDetailActivity menstrualDetailActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1069742595, i, -1, "com.heytap.health.menstrual_period.ui.fragment.MenstrualCalendarFragment.publishDateBar.<anonymous> (MenstrualCalendarFragment.kt:195)");
            }
            CycleViewModel cycleViewModelK1 = menstrualCalendarFragment.k1();
            boolean zChangedInstance = composer.changedInstance(menstrualCalendarFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.oub
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCalendarFragment.h2(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(menstrualCalendarFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.qub
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCalendarFragment.m2(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            boolean zChangedInstance3 = composer.changedInstance(menstrualDetailActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.rub
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCalendarFragment.n2(menstrualDetailActivity);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            win.e(cycleViewModelK1, function0, function02, (Function0) objRememberedValue3, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit a1(MenstrualCalendarFragment menstrualCalendarFragment, LocalDate startDate, LocalDate endDate, boolean z) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("MenstrualCalendarFrg", "onCycleChange " + startDate + " - " + endDate + ", changeToPeriod=" + z);
        if (menstrualCalendarFragment.k1().v0(startDate)) {
            iin.e(w0h.j(R$string.menstrual_cycle_has_end));
        }
        menstrualCalendarFragment.k1().B0(startDate, endDate, z);
        if (z45.j(startDate, endDate)) {
            menstrualCalendarFragment.q1().notifyItemChanged(menstrualCalendarFragment.q1().u(endDate), CollectionsKt.listOf(Integer.valueOf(MenstrualMonthAdapter.Event.STYLE.getType()), CollectionsKt.listOf((Object[]) new LocalDate[]{startDate, endDate}), Boolean.valueOf(z)));
        } else {
            MenstrualMonthAdapter menstrualMonthAdapterQ1 = menstrualCalendarFragment.q1();
            int iU = menstrualCalendarFragment.q1().u(startDate);
            MenstrualMonthAdapter.Event event = MenstrualMonthAdapter.Event.STYLE;
            menstrualMonthAdapterQ1.notifyItemChanged(iU, CollectionsKt.listOf(Integer.valueOf(event.getType()), CollectionsKt.listOf((Object[]) new LocalDate[]{startDate, z45.g(startDate)}), Boolean.valueOf(z)));
            menstrualCalendarFragment.q1().notifyItemChanged(menstrualCalendarFragment.q1().u(endDate), CollectionsKt.listOf(Integer.valueOf(event.getType()), CollectionsKt.listOf((Object[]) new LocalDate[]{z45.o(endDate), endDate}), Boolean.valueOf(z)));
        }
        return Unit.INSTANCE;
    }

    public static final Unit b1(MenstrualCalendarFragment menstrualCalendarFragment, int i, Composer composer, int i2) {
        menstrualCalendarFragment.T0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SymptomViewModel getSymptomViewModel() {
        return (SymptomViewModel) this.symptomViewModel.getValue();
    }

    public static final Unit h2(MenstrualCalendarFragment menstrualCalendarFragment) {
        menstrualCalendarFragment.S1();
        return Unit.INSTANCE;
    }

    public static final CycleViewModel j1(MenstrualCalendarFragment menstrualCalendarFragment) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCalendarFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CycleViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CycleViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CycleViewModel k1() {
        return (CycleViewModel) this.cycleViewModel.getValue();
    }

    public static final Unit m2(MenstrualCalendarFragment menstrualCalendarFragment) {
        menstrualCalendarFragment.U1();
        return Unit.INSTANCE;
    }

    private final HistoryAnalysisViewModel n1() {
        return (HistoryAnalysisViewModel) this.historyAnalysisViewModel.getValue();
    }

    public static final Unit n2(MenstrualDetailActivity menstrualDetailActivity) {
        menstrualDetailActivity.Ka();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final dsn o1() {
        return (dsn) this.trackUtil.getValue();
    }

    private final void parseIntent() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Intent intent = fragmentActivityRequireActivity.getIntent();
        boolean booleanExtra = intent.getBooleanExtra("fromCycleSetting", false);
        f2b.o("MenstrualCalendarFrg", "parseIntent isFromSetting=" + booleanExtra);
        if (booleanExtra) {
            CycleSetting cycleSettingO = fl4.INSTANCE.o();
            long latestDay = cycleSettingO.getLatestDay();
            int periodDays = cycleSettingO.getPeriodDays();
            f2b.o("MenstrualCalendarFrg", "parseIntent latestDay=" + z45.t(latestDay) + ", periodDays=" + periodDays);
            if (latestDay > 0) {
                CycleViewModel cycleViewModelK1 = k1();
                LocalDate localDateT = z45.t(latestDay);
                LocalDate localDateT2 = z45.t(z45.b(latestDay, periodDays));
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                cycleViewModelK1.B0(localDateT, (LocalDate) RangesKt.coerceAtMost(localDateT2, localDateNow), true);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String stringExtra = intent.getStringExtra("date");
        f2b.o("MenstrualCalendarFrg", "parseIntent date=" + stringExtra);
        if (!TextUtils.isEmpty(stringExtra)) {
            Intrinsics.checkNotNull(stringExtra);
            jCurrentTimeMillis = stringExtra.length() > 8 ? Long.parseLong(stringExtra) : i55.d(stringExtra);
        }
        this.jumpDate = z45.t(jCurrentTimeMillis);
        k1().M0(this.jumpDate);
        getSymptomViewModel().W(this.jumpDate);
        k1().I0(this.jumpDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenstrualMonthAdapter q1() {
        return (MenstrualMonthAdapter) this.vpAdapter.getValue();
    }

    public static final HistoryAnalysisViewModel r1(MenstrualCalendarFragment menstrualCalendarFragment) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCalendarFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (HistoryAnalysisViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HistoryAnalysisViewModel.class);
    }

    public static final Unit s1(Integer num) {
        return Unit.INSTANCE;
    }

    public static final SymptomViewModel s2(MenstrualCalendarFragment menstrualCalendarFragment) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCalendarFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SymptomViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SymptomViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t1(Integer num) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dsn t2() {
        return new dsn();
    }

    public static final Unit u1(MenstrualCalendarFragment menstrualCalendarFragment, List list) {
        bk4.INSTANCE.b("MenstrualCalendarFrg", "cycle data back, size:" + list.size());
        MenstrualMonthAdapter menstrualMonthAdapterQ1 = menstrualCalendarFragment.q1();
        Intrinsics.checkNotNull(list);
        menstrualMonthAdapterQ1.y(list);
        menstrualCalendarFragment.p2("refreshCycleList");
        return Unit.INSTANCE;
    }

    public static final Unit v1(MenstrualCalendarFragment menstrualCalendarFragment, CycleViewModel.CycleDate cycleDate) {
        f2b.o("MenstrualCalendarFrg", "cycleCurDateLiveData changed in initData: " + cycleDate);
        int iZ = menstrualCalendarFragment.q1().z(cycleDate.getLocalDate());
        f2b.o("MenstrualCalendarFrg", "monthIndex=" + iZ + ", current vpPosLiveData=" + menstrualCalendarFragment.k1().q0().getValue());
        Integer value = menstrualCalendarFragment.k1().q0().getValue();
        if (value == null || value.intValue() != iZ) {
            menstrualCalendarFragment.k1().q0().setValue(Integer.valueOf(iZ));
        }
        return Unit.INSTANCE;
    }

    public static final MenstrualMonthAdapter w2(MenstrualCalendarFragment menstrualCalendarFragment) {
        return new MenstrualMonthAdapter(new mo5(menstrualCalendarFragment.k1(), CollectionsKt.emptyList(), menstrualCalendarFragment.new c()));
    }

    public static final Unit z1(MenstrualCalendarFragment menstrualCalendarFragment, Boolean bool) {
        f2b.o("MenstrualCalendarFrg", "from CycleDeviceApi cycleChangeLiveData");
        menstrualCalendarFragment.k1().G0();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void T0(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(301642518);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(301642518, i2, -1, "com.heytap.health.menstrual_period.ui.fragment.MenstrualCalendarFragment.CalendarPage (MenstrualCalendarFragment.kt:273)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            LiveData<NearUIConfig.Status> liveDataP = com.heytap.health.base.resposiveui.config.a.m(context).p();
            Intrinsics.checkNotNullExpressionValue(liveDataP, "getUiStatus(...)");
            final boolean z = U0(LiveDataAdapterKt.observeAsState(liveDataP, NearUIConfig.Status.UNKNOWN, composerStartRestartGroup, 48)) == NearUIConfig.Status.FOLD;
            long jColor = ColorKt.Color(o84.r(context));
            long jColor2 = ColorKt.Color(w0h.e(R$color.menstrual_common_bg));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), jColor, null, 2, null), 0.0f, 0.0f, 0.0f, Dp.m4370constructorimpl(24), 7, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierM202backgroundbw27NRU$default = BackgroundKt.m202backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), jColor2, null, 2, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM202backgroundbw27NRU$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.hub
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCalendarFragment.V0(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startMovableGroup(-12527008, Boolean.valueOf(z));
            Modifier modifierC = dv0.c(BackgroundKt.m202backgroundbw27NRU$default(companion, jColor2, null, 2, null));
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.iub
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualCalendarFragment.W0(this.i, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            boolean zChanged = composerStartRestartGroup.changed(z);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.jub
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualCalendarFragment.X0(z, (ViewPager2) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            AndroidView_androidKt.AndroidView(function1, modifierC, (Function1) objRememberedValue3, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endMovableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startMovableGroup(-1701593969, Boolean.valueOf(z));
            SymptomViewModel symptomViewModel = getSymptomViewModel();
            CycleViewModel cycleViewModelK1 = k1();
            HistoryAnalysisViewModel historyAnalysisViewModelN1 = n1();
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.kub
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualCalendarFragment.Z0(this.i, (LocalDate) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function1 function12 = (Function1) objRememberedValue4;
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function3() { // from class: com.oplus.aiunit.vision.lub
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MenstrualCalendarFragment.a1(this.i, (LocalDate) obj, (LocalDate) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            CycleAnalysisListKt.D(symptomViewModel, cycleViewModelK1, historyAnalysisViewModelN1, function12, (Function3) objRememberedValue5, false, false, false, composerStartRestartGroup, 0, 224);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endMovableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.mub
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualCalendarFragment.b1(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void Y1() {
        FragmentActivity activity = getActivity();
        final MenstrualDetailActivity menstrualDetailActivity = activity instanceof MenstrualDetailActivity ? (MenstrualDetailActivity) activity : null;
        if (menstrualDetailActivity != null && menstrualDetailActivity.ya() == 0) {
            menstrualDetailActivity.Ia(ComposableLambdaKt.composableLambdaInstance(-1069742595, true, new Function2() { // from class: com.oplus.aiunit.vision.nub
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualCalendarFragment.Z1(this.i, menstrualDetailActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return 0;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.o("MenstrualCalendarFrg", "initData");
        k1().f0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.avb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.s1((Integer) obj);
            }
        }));
        getSymptomViewModel().I().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.bvb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.t1((Integer) obj);
            }
        }));
        k1().a0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.cvb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.u1(this.i, (List) obj);
            }
        }));
        k1().Y().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.dvb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.v1(this.i, (CycleViewModel.CycleDate) obj);
            }
        }));
        CycleDeviceApi.Companion companion = CycleDeviceApi.INSTANCE;
        companion.a().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.fub
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.z1(this.i, (Boolean) obj);
            }
        }));
        companion.b().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.gub
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCalendarFragment.A1(this.i, (Boolean) obj);
            }
        }));
        parseIntent();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        f2b.o("MenstrualCalendarFrg", "initView");
        this.j = view;
        BounceNestedScrollView bounceNestedScrollView = this.bounceScrollView;
        CommonScrollTopLineView commonScrollTopLineView = this.scrollTopLine;
        if (bounceNestedScrollView == null || commonScrollTopLineView == null) {
            return;
        }
        commonScrollTopLineView.m(requireContext(), bounceNestedScrollView);
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BounceNestedScrollView bounceNestedScrollView = new BounceNestedScrollView(requireContext());
        bounceNestedScrollView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bounceNestedScrollView.setClipToPadding(false);
        bounceNestedScrollView.setFillViewport(true);
        this.bounceScrollView = bounceNestedScrollView;
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(2065186385, true, new Function2() { // from class: com.oplus.aiunit.vision.zub
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MenstrualCalendarFragment.X1(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        linearLayout.addView(composeView);
        bounceNestedScrollView.addView(linearLayout);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (getResources().getDisplayMetrics().density * 0.67f), 1);
        CommonScrollTopLineView commonScrollTopLineView = new CommonScrollTopLineView(requireContext());
        commonScrollTopLineView.setId(R$id.vp_line);
        commonScrollTopLineView.setLayoutParams(new FrameLayout.LayoutParams(-1, iCoerceAtLeast, 48));
        commonScrollTopLineView.setAlpha(0.0f);
        commonScrollTopLineView.setBackgroundColor(ContextCompat.getColor(requireContext(), com.heytap.health.health_base.R$color.health_base_black_1a00));
        this.scrollTopLine = commonScrollTopLineView;
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(bounceNestedScrollView);
        frameLayout.addView(commonScrollTopLineView);
        return frameLayout;
    }

    public final void p2(String reason) {
        int iIntValue;
        LocalDate localDate;
        ViewPager2 viewPager2 = this.monthViewPager;
        if (viewPager2 == null) {
            return;
        }
        Integer value = k1().q0().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            CycleViewModel.CycleDate value2 = k1().Y().getValue();
            Integer numValueOf = (value2 == null || (localDate = value2.getLocalDate()) == null) ? null : Integer.valueOf(q1().z(localDate));
            if (numValueOf == null) {
                return;
            } else {
                iIntValue = numValueOf.intValue();
            }
        }
        if (viewPager2.getCurrentItem() != iIntValue) {
            f2b.o("MenstrualCalendarFrg", "restoreVpPosition from " + viewPager2.getCurrentItem() + " to " + iIntValue + ", reason:" + reason);
            viewPager2.setCurrentItem(iIntValue, false);
        }
    }
}
