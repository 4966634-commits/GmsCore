package com.heytap.health.menstrual_period.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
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
import androidx.viewpager.widget.ViewPager;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.view.BounceNestedScrollView;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.healthbase.view.MultiTouchViewPage;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.adapter.CycleViewPagerAdapter;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.ui.MenstrualDetailActivity;
import com.heytap.health.menstrual_period.ui.fragment.MenstrualCycleFragment;
import com.heytap.health.menstrual_period.view.compose.CycleAnalysisListKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.pl4;
import com.oplus.aiunit.vision.w0h;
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
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010!\u001a\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010!\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006V²\u0006\u0014\u0010Q\u001a\n P*\u0004\u0018\u00010\u000e0\u000e8\nX\u008a\u0084\u0002²\u0006 \u0010S\u001a\u0016\u0012\u0004\u0012\u00020E P*\n\u0012\u0004\u0012\u00020E\u0018\u00010R0R8\nX\u008a\u0084\u0002²\u0006\u0014\u0010U\u001a\n P*\u0004\u0018\u00010T0T8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/fragment/MenstrualCycleFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "Q0", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/viewpager/widget/ViewPager;", "viewpager", "o1", "(Landroidx/viewpager/widget/ViewPager;)V", "parseIntent", "A1", "B1", "", "h0", "()I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "L1", "initData", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "n", "Lkotlin/Lazy;", "f1", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "o", "getSymptomViewModel", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", TtmlNode.TAG_P, "j1", "()Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "historyAnalysisViewModel", "Ljava/time/LocalDate;", "q", "Ljava/time/LocalDate;", "jumpDate", "Lcom/oplus/aiunit/vision/dsn;", "r", "k1", "()Lcom/oplus/aiunit/vision/dsn;", "trackUtil", "Lcom/heytap/health/base/view/BounceNestedScrollView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/base/view/BounceNestedScrollView;", "bounceScrollView", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "t", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "scrollTopLine", "Lcom/heytap/health/menstrual_period/adapter/CycleViewPagerAdapter;", "u", "i1", "()Lcom/heytap/health/menstrual_period/adapter/CycleViewPagerAdapter;", "cycleVpAdapter", "Lcom/oplus/aiunit/vision/xh4;", "v", "Lcom/oplus/aiunit/vision/xh4;", "dateBarCycle", "w", "I", "dateBarPos", "x", "dateBarTotal", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "kotlin.jvm.PlatformType", "vpCyclePos", "", "historyCycles", "Lcom/heytap/health/base/resposiveui/config/NearUIConfig$Status;", "uiStateValue", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleFragment.kt\ncom/heytap/health/menstrual_period/ui/fragment/MenstrualCycleFragment\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,396:1\n77#2:397\n154#3:398\n74#4,6:399\n80#4:433\n74#4,6:434\n80#4:468\n84#4:485\n84#4:502\n78#5,11:405\n78#5,11:440\n91#5:484\n91#5:501\n456#6,8:416\n464#6,3:430\n456#6,8:451\n464#6,3:465\n467#6,3:481\n467#6,3:498\n3737#7,6:424\n3737#7,6:459\n1225#8,6:469\n1225#8,6:475\n1225#8,6:486\n1225#8,6:492\n1225#8,6:503\n1225#8,6:509\n1225#8,6:515\n81#9:521\n81#9:522\n81#9:523\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleFragment.kt\ncom/heytap/health/menstrual_period/ui/fragment/MenstrualCycleFragment\n*L\n241#1:397\n252#1:398\n248#1:399,6\n248#1:433\n254#1:434,6\n254#1:468\n254#1:485\n248#1:502\n248#1:405,11\n254#1:440,11\n254#1:484\n248#1:501\n248#1:416,8\n248#1:430,3\n254#1:451,8\n254#1:465,3\n254#1:481,3\n248#1:498,3\n248#1:424,6\n254#1:459,6\n262#1:469,6\n268#1:475,6\n288#1:486,6\n292#1:492,6\n188#1:503,6\n189#1:509,6\n190#1:515,6\n237#1:521\n238#1:522\n242#1:523\n*E\n"})
/* loaded from: classes10.dex */
public final class MenstrualCycleFragment extends BaseFragment {
    public static final int z = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yvb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCycleFragment.b1(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jwb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCycleFragment.X1(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy historyAnalysisViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nwb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualCycleFragment.n1(this.i);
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
    @NotNull
    public final Lazy cycleVpAdapter;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Cycle dateBarCycle;

    /* renamed from: w, reason: from kotlin metadata */
    public int dateBarPos;

    /* renamed from: x, reason: from kotlin metadata */
    public int dateBarTotal;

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

    public MenstrualCycleFragment() {
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.jumpDate = localDateNow;
        this.trackUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.owb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualCycleFragment.Y1();
            }
        });
        this.cycleVpAdapter = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pwb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MenstrualCycleFragment.c1(this.i);
            }
        });
    }

    private final void A1() {
        Integer value = f1().p0().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) - 1;
        f2b.o("MenstrualCycleFrg", "onClickLastBtn: goingItem=" + iIntValue);
        if (iIntValue >= 0) {
            f1().p0().setValue(Integer.valueOf(iIntValue));
        }
    }

    private final void B1() {
        Integer value = f1().p0().getValue();
        int iIntValue = (value != null ? value.intValue() : 0) + 1;
        f2b.o("MenstrualCycleFrg", "onClickNextBtn: goingItem=" + iIntValue);
        if (iIntValue < i1().getCount()) {
            f1().p0().setValue(Integer.valueOf(iIntValue));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit C1(MenstrualCycleFragment menstrualCycleFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(812532085, i, -1, "com.heytap.health.menstrual_period.ui.fragment.MenstrualCycleFragment.onCreateView.<anonymous>.<anonymous> (MenstrualCycleFragment.kt:129)");
            }
            menstrualCycleFragment.Q0(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit N1(final MenstrualCycleFragment menstrualCycleFragment, Cycle cycle, int i, int i2, final MenstrualDetailActivity menstrualDetailActivity, Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1140668961, i3, -1, "com.heytap.health.menstrual_period.ui.fragment.MenstrualCycleFragment.publishDateBar.<anonymous> (MenstrualCycleFragment.kt:182)");
            }
            CycleViewModel cycleViewModelF1 = menstrualCycleFragment.f1();
            boolean zChangedInstance = composer.changedInstance(menstrualCycleFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.iwb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCycleFragment.R1(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(menstrualCycleFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.kwb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCycleFragment.S1(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            boolean zChangedInstance3 = composer.changedInstance(menstrualDetailActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.lwb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCycleFragment.U1(menstrualDetailActivity);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            pl4.e(cycleViewModelF1, cycle, i, i2, function0, function02, (Function0) objRememberedValue3, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Integer R0(State<Integer> state) {
        return state.getValue();
    }

    public static final Unit R1(MenstrualCycleFragment menstrualCycleFragment) {
        menstrualCycleFragment.A1();
        return Unit.INSTANCE;
    }

    public static final List<Cycle> S0(State<? extends List<Cycle>> state) {
        return state.getValue();
    }

    public static final Unit S1(MenstrualCycleFragment menstrualCycleFragment) {
        menstrualCycleFragment.B1();
        return Unit.INSTANCE;
    }

    public static final NearUIConfig.Status T0(State<? extends NearUIConfig.Status> state) {
        return state.getValue();
    }

    public static final Unit U0(MenstrualCycleFragment menstrualCycleFragment) {
        menstrualCycleFragment.L1();
        return Unit.INSTANCE;
    }

    public static final Unit U1(MenstrualDetailActivity menstrualDetailActivity) {
        menstrualDetailActivity.Ka();
        return Unit.INSTANCE;
    }

    public static final MultiTouchViewPage V0(MenstrualCycleFragment menstrualCycleFragment, Context it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        MultiTouchViewPage multiTouchViewPage = new MultiTouchViewPage(menstrualCycleFragment.requireActivity());
        multiTouchViewPage.setLayoutParams(new ViewGroup.LayoutParams(-1, w0h.b(bra.j() ? 396.0f : 372.0f)));
        multiTouchViewPage.setNestedScrollingEnabled(false);
        multiTouchViewPage.setClipChildren(true);
        multiTouchViewPage.setClipToPadding(true);
        menstrualCycleFragment.o1(multiTouchViewPage);
        return multiTouchViewPage;
    }

    public static final Unit W0(MenstrualCycleFragment menstrualCycleFragment, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<unused var>");
        f2b.o("MenstrualCycleFrg", "go to SymptomDetail");
        FragmentActivity fragmentActivityRequireActivity = menstrualCycleFragment.requireActivity();
        MenstrualDetailActivity menstrualDetailActivity = fragmentActivityRequireActivity instanceof MenstrualDetailActivity ? (MenstrualDetailActivity) fragmentActivityRequireActivity : null;
        if (menstrualDetailActivity != null) {
            menstrualDetailActivity.Ea();
        }
        return Unit.INSTANCE;
    }

    public static final Unit X0(MenstrualCycleFragment menstrualCycleFragment, LocalDate startDate, LocalDate endDate, boolean z2) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("MenstrualCycleFrg", "onCycleChange: " + startDate + " - " + endDate + Consistents.SPLIT_DOS + z2);
        if (menstrualCycleFragment.f1().v0(startDate)) {
            iin.e(w0h.j(R$string.menstrual_cycle_has_end));
        }
        menstrualCycleFragment.f1().B0(startDate, endDate, z2);
        return Unit.INSTANCE;
    }

    public static final SymptomViewModel X1(MenstrualCycleFragment menstrualCycleFragment) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCycleFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SymptomViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SymptomViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dsn Y1() {
        return new dsn();
    }

    public static final Unit Z0(MenstrualCycleFragment menstrualCycleFragment, int i, Composer composer, int i2) {
        menstrualCycleFragment.Q0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final CycleViewModel b1(MenstrualCycleFragment menstrualCycleFragment) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCycleFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (CycleViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(CycleViewModel.class);
    }

    public static final CycleViewPagerAdapter c1(final MenstrualCycleFragment menstrualCycleFragment) {
        return new CycleViewPagerAdapter(CollectionsKt.emptyList(), new Function1() { // from class: com.oplus.aiunit.vision.cwb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.e1(this.i, (LocalDate) obj);
            }
        }, menstrualCycleFragment.f1().Y());
    }

    public static final Unit e1(MenstrualCycleFragment menstrualCycleFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        f2b.o("MenstrualCycleFrg", "onDateSelected: " + date);
        menstrualCycleFragment.k1().i(date);
        menstrualCycleFragment.f1().M0(date);
        menstrualCycleFragment.getSymptomViewModel().W(date);
        menstrualCycleFragment.f1().I0(date);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CycleViewModel f1() {
        return (CycleViewModel) this.cycleViewModel.getValue();
    }

    private final SymptomViewModel getSymptomViewModel() {
        return (SymptomViewModel) this.symptomViewModel.getValue();
    }

    private final HistoryAnalysisViewModel j1() {
        return (HistoryAnalysisViewModel) this.historyAnalysisViewModel.getValue();
    }

    private final dsn k1() {
        return (dsn) this.trackUtil.getValue();
    }

    public static final HistoryAnalysisViewModel n1(MenstrualCycleFragment menstrualCycleFragment) {
        FragmentActivity fragmentActivityRequireActivity = menstrualCycleFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (HistoryAnalysisViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(HistoryAnalysisViewModel.class);
    }

    private final void parseIntent() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Intent intent = fragmentActivityRequireActivity.getIntent();
        boolean booleanExtra = intent.getBooleanExtra("fromCycleSetting", false);
        f2b.o("MenstrualCycleFrg", "parseIntent: isFromSetting=" + booleanExtra);
        if (booleanExtra) {
            CycleSetting cycleSettingO = fl4.INSTANCE.o();
            long latestDay = cycleSettingO.getLatestDay();
            int periodDays = cycleSettingO.getPeriodDays();
            f2b.o("MenstrualCycleFrg", "parseIntent: latestDay=" + z45.t(latestDay) + ", periodDays=" + periodDays);
            if (latestDay > 0) {
                CycleViewModel cycleViewModelF1 = f1();
                LocalDate localDateT = z45.t(latestDay);
                LocalDate localDateT2 = z45.t(z45.b(latestDay, periodDays));
                LocalDate localDateNow = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
                cycleViewModelF1.B0(localDateT, (LocalDate) RangesKt.coerceAtMost(localDateT2, localDateNow), true);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String stringExtra = intent.getStringExtra("date");
        f2b.o("MenstrualCycleFrg", "parseIntent: DATE=" + stringExtra);
        if (stringExtra != null && stringExtra.length() != 0) {
            jCurrentTimeMillis = stringExtra.length() > 8 ? Long.parseLong(stringExtra) : i55.d(stringExtra);
        }
        this.jumpDate = z45.t(jCurrentTimeMillis);
        f1().M0(this.jumpDate);
        getSymptomViewModel().W(this.jumpDate);
        f1().I0(this.jumpDate);
    }

    public static final Unit q1(ViewPager viewPager, Integer num) throws Resources.NotFoundException {
        f2b.o("MenstrualCycleFrg", "vpCyclePosLiveData changed: " + num + ", curItem=" + viewPager.getCurrentItem());
        int currentItem = viewPager.getCurrentItem();
        if (num == null || num.intValue() != currentItem) {
            Intrinsics.checkNotNull(num);
            viewPager.setCurrentItem(num.intValue(), false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r1(Integer num) {
        return Unit.INSTANCE;
    }

    public static final Unit s1(Integer num) {
        return Unit.INSTANCE;
    }

    public static final Unit t1(MenstrualCycleFragment menstrualCycleFragment, List list) {
        f2b.o("MenstrualCycleFrg", "cycle data back: size=" + list.size());
        CycleViewPagerAdapter cycleViewPagerAdapterI1 = menstrualCycleFragment.i1();
        Intrinsics.checkNotNull(list);
        cycleViewPagerAdapterI1.i(list);
        LocalDate localDateU = menstrualCycleFragment.f1().U();
        int iE = menstrualCycleFragment.i1().e(localDateU);
        f2b.o("MenstrualCycleFrg", "cycle data updated, reposition to: date=" + localDateU + ", position=" + iE);
        if (iE >= 0 && iE < menstrualCycleFragment.i1().getCount()) {
            menstrualCycleFragment.f1().p0().setValue(Integer.valueOf(iE));
        }
        return Unit.INSTANCE;
    }

    public static final Unit u1(MenstrualCycleFragment menstrualCycleFragment, CycleViewModel.CycleDate cycleDate) {
        Integer value;
        f2b.o("MenstrualCycleFrg", "cycle curDate changed: " + cycleDate);
        int iE = menstrualCycleFragment.i1().e(cycleDate.getLocalDate());
        f2b.o("MenstrualCycleFrg", "cycle curDate changed: cycleIndex=" + iE + ", vpCurItem=" + menstrualCycleFragment.f1().p0().getValue());
        if (menstrualCycleFragment.f1().p0().getValue() == null || (value = menstrualCycleFragment.f1().p0().getValue()) == null || value.intValue() != iE) {
            menstrualCycleFragment.f1().p0().setValue(Integer.valueOf(iE));
        }
        return Unit.INSTANCE;
    }

    public static final Unit v1(MenstrualCycleFragment menstrualCycleFragment, Boolean bool) {
        f2b.o("MenstrualCycleFrg", "from CycleDeviceApi cycleChangeLiveData");
        menstrualCycleFragment.f1().G0();
        return Unit.INSTANCE;
    }

    public static final Unit z1(MenstrualCycleFragment menstrualCycleFragment, Boolean bool) {
        f2b.o("MenstrualCycleFrg", "from CycleDeviceApi symptomChangeLiveData");
        menstrualCycleFragment.getSymptomViewModel().S();
        return Unit.INSTANCE;
    }

    public final void L1() {
        FragmentActivity activity = getActivity();
        final MenstrualDetailActivity menstrualDetailActivity = activity instanceof MenstrualDetailActivity ? (MenstrualDetailActivity) activity : null;
        if (menstrualDetailActivity != null && menstrualDetailActivity.ya() == 1) {
            final Cycle cycle = this.dateBarCycle;
            final int i = this.dateBarPos;
            final int i2 = this.dateBarTotal;
            menstrualDetailActivity.Ia(ComposableLambdaKt.composableLambdaInstance(1140668961, true, new Function2() { // from class: com.oplus.aiunit.vision.bwb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualCycleFragment.N1(this.i, cycle, i, i2, menstrualDetailActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Q0(Composer composer, final int i) {
        int i2;
        Cycle cycleD;
        Composer composerStartRestartGroup = composer.startRestartGroup(-829691794);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-829691794, i2, -1, "com.heytap.health.menstrual_period.ui.fragment.MenstrualCycleFragment.CyclePage (MenstrualCycleFragment.kt:235)");
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(f1().p0(), 0, composerStartRestartGroup, 48);
            List<Cycle> listS0 = S0(LiveDataAdapterKt.observeAsState(f1().h0(), CollectionsKt.emptyList(), composerStartRestartGroup, 48));
            Intrinsics.checkNotNullExpressionValue(listS0, "CyclePage$lambda$26(...)");
            if (listS0.isEmpty()) {
                cycleD = null;
            } else {
                CycleViewPagerAdapter cycleViewPagerAdapterI1 = i1();
                Integer numR0 = R0(stateObserveAsState);
                Intrinsics.checkNotNullExpressionValue(numR0, "CyclePage$lambda$25(...)");
                cycleD = cycleViewPagerAdapterI1.d(numR0.intValue());
            }
            int count = i1().getCount();
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            LiveData<NearUIConfig.Status> liveDataP = a.m(context).p();
            Intrinsics.checkNotNullExpressionValue(liveDataP, "getUiStatus(...)");
            boolean z2 = T0(LiveDataAdapterKt.observeAsState(liveDataP, NearUIConfig.Status.UNKNOWN, composerStartRestartGroup, 48)) == NearUIConfig.Status.FOLD;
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
            this.dateBarCycle = cycleD;
            Integer numR02 = R0(stateObserveAsState);
            Intrinsics.checkNotNullExpressionValue(numR02, "CyclePage$lambda$25(...)");
            this.dateBarPos = numR02.intValue();
            this.dateBarTotal = count;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.dwb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MenstrualCycleFragment.U0(this.i);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startMovableGroup(851346488, Boolean.valueOf(z2));
            Modifier modifierC = dv0.c(BackgroundKt.m202backgroundbw27NRU$default(companion, jColor2, null, 2, null));
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.ewb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualCycleFragment.V0(this.i, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            AndroidView_androidKt.AndroidView((Function1) objRememberedValue2, modifierC, null, composerStartRestartGroup, 0, 4);
            composerStartRestartGroup.endMovableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startMovableGroup(1065588688, Boolean.valueOf(z2));
            SymptomViewModel symptomViewModel = getSymptomViewModel();
            CycleViewModel cycleViewModelF1 = f1();
            HistoryAnalysisViewModel historyAnalysisViewModelJ1 = j1();
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.fwb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MenstrualCycleFragment.W0(this.i, (LocalDate) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function3() { // from class: com.oplus.aiunit.vision.gwb
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MenstrualCycleFragment.X0(this.i, (LocalDate) obj, (LocalDate) obj2, ((Boolean) obj3).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            CycleAnalysisListKt.D(symptomViewModel, cycleViewModelF1, historyAnalysisViewModelJ1, function1, (Function3) objRememberedValue4, false, false, false, composerStartRestartGroup, 0, 224);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.hwb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MenstrualCycleFragment.Z0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return 0;
    }

    public final CycleViewPagerAdapter i1() {
        return (CycleViewPagerAdapter) this.cycleVpAdapter.getValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.o("MenstrualCycleFrg", "initData");
        f1().f0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.qwb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.r1((Integer) obj);
            }
        }));
        getSymptomViewModel().I().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.rwb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.s1((Integer) obj);
            }
        }));
        f1().h0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.swb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.t1(this.i, (List) obj);
            }
        }));
        f1().Y().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.twb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.u1(this.i, (CycleViewModel.CycleDate) obj);
            }
        }));
        CycleDeviceApi.Companion companion = CycleDeviceApi.INSTANCE;
        companion.a().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.uwb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.v1(this.i, (Boolean) obj);
            }
        }));
        companion.b().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.zvb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.z1(this.i, (Boolean) obj);
            }
        }));
        parseIntent();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        f2b.o("MenstrualCycleFrg", "initView");
        this.j = view;
        BounceNestedScrollView bounceNestedScrollView = this.bounceScrollView;
        CommonScrollTopLineView commonScrollTopLineView = this.scrollTopLine;
        if (bounceNestedScrollView == null || commonScrollTopLineView == null) {
            return;
        }
        commonScrollTopLineView.m(requireContext(), bounceNestedScrollView);
    }

    public final void o1(final ViewPager viewpager) throws Resources.NotFoundException {
        viewpager.setOffscreenPageLimit(1);
        viewpager.setAdapter(i1());
        LocalDate localDateU = f1().U();
        int iE = i1().e(localDateU);
        f2b.o("MenstrualCycleFrg", "initCycleVp2: initialDate=" + localDateU + ", initialPosition=" + iE);
        if (iE >= 0 && iE < i1().getCount()) {
            viewpager.setCurrentItem(iE, false);
            f1().p0().setValue(Integer.valueOf(iE));
        }
        viewpager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.menstrual_period.ui.fragment.MenstrualCycleFragment$initCycleVp2$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                f2b.o("MenstrualCycleFrg", "onPageSelected: position=" + position);
                Integer value = this.i.f1().p0().getValue();
                if (value != null && value.intValue() == position) {
                    return;
                }
                this.i.f1().p0().setValue(Integer.valueOf(position));
            }
        });
        f1().p0().observe(getViewLifecycleOwner(), new b(new Function1() { // from class: com.oplus.aiunit.vision.mwb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MenstrualCycleFragment.q1(viewpager, (Integer) obj);
            }
        }));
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
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(812532085, true, new Function2() { // from class: com.oplus.aiunit.vision.awb
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MenstrualCycleFragment.C1(this.i, (Composer) obj, ((Integer) obj2).intValue());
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
}
