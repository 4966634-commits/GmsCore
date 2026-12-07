package com.heytap.sports.record.details.running;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.record.details.bean.RunningPostureVideoEntity;
import com.heytap.sports.record.details.running.RunningPosturePagerAdapter;
import com.heytap.sports.record.details.running.pager.TouchdownBalancePageKt;
import com.heytap.sports.record.details.running.pager.TouchdownTimePageKt;
import com.heytap.sports.record.details.running.pager.VerticalAmplitudePageKt;
import com.heytap.sports.record.details.running.pager.VerticalStrideRatioPageKt;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/heytap/sports/record/details/running/RunningPosturePagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/sports/record/details/running/RunningPosturePagerAdapter$ViewHolder;", "Lcom/heytap/health/base/base/BaseActivity;", "act", "", "pageIndexList", "", "duration", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "<init>", "(Lcom/heytap/health/base/base/BaseActivity;[IJLcom/heytap/databaseengine/model/RunExtra;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "B", "(Landroid/view/ViewGroup;I)Lcom/heytap/sports/record/details/running/RunningPosturePagerAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "", "w", "(Lcom/heytap/sports/record/details/running/RunningPosturePagerAdapter$ViewHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "[I", "j", "J", "k", "Lcom/heytap/databaseengine/model/RunExtra;", "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/sports/record/details/vm/SportChartDataViewModel;", "chartVM", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "recordVM", "ViewHolder", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunningPosturePagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunningPosturePagerAdapter.kt\ncom/heytap/sports/record/details/running/RunningPosturePagerAdapter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,136:1\n1225#2,6:137\n1225#2,6:143\n1225#2,6:149\n1225#2,6:155\n*S KotlinDebug\n*F\n+ 1 RunningPosturePagerAdapter.kt\ncom/heytap/sports/record/details/running/RunningPosturePagerAdapter\n*L\n67#1:137,6\n81#1:143,6\n95#1:149,6\n109#1:155,6\n*E\n"})
/* loaded from: classes7.dex */
public final class RunningPosturePagerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final int[] pageIndexList;

    /* renamed from: j, reason: from kotlin metadata */
    public final long duration;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public final RunExtra runExtra;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final SportChartDataViewModel chartVM;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final SportRecordViewModel recordVM;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/sports/record/details/running/RunningPosturePagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "view", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/compose/ui/platform/ComposeView;", "G", "()Landroidx/compose/ui/platform/ComposeView;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ComposeView view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ComposeView view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final ComposeView getView() {
            return this.view;
        }
    }

    public RunningPosturePagerAdapter(@NotNull BaseActivity act, @NotNull int[] pageIndexList, long j, @Nullable RunExtra runExtra) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(pageIndexList, "pageIndexList");
        this.pageIndexList = pageIndexList;
        this.duration = j;
        this.runExtra = runExtra;
        this.chartVM = (SportChartDataViewModel) new ViewModelProvider(act).get(SportChartDataViewModel.class);
        this.recordVM = (SportRecordViewModel) new ViewModelProvider(act).get(SportRecordViewModel.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit A(RunningPosturePagerAdapter runningPosturePagerAdapter, Composer composer, int i) {
        Composer composer2;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1768377579, i, -1, "com.heytap.sports.record.details.running.RunningPosturePagerAdapter.onBindViewHolder.<anonymous> (RunningPosturePagerAdapter.kt:101)");
            }
            long j = runningPosturePagerAdapter.duration;
            RunExtra runExtra = runningPosturePagerAdapter.runExtra;
            int verticalRatioEvaluate = runExtra != null ? runExtra.getVerticalRatioEvaluate() : 0;
            RunExtra runExtra2 = runningPosturePagerAdapter.runExtra;
            int avgVerticalRatio = runExtra2 != null ? runExtra2.getAvgVerticalRatio() : 0;
            MutableState<List<HealthCandleEntry>> mutableStateL0 = runningPosturePagerAdapter.chartVM.l0();
            MutableState<Float> mutableStateG = runningPosturePagerAdapter.chartVM.G();
            MutableState<List<RunningPostureVideoEntity>> mutableStateZ = runningPosturePagerAdapter.recordVM.Z();
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = RunningPosturePagerAdapter$onBindViewHolder$4$1$1.INSTANCE;
                composer2 = composer;
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                composer2 = composer;
            }
            VerticalStrideRatioPageKt.A(j, verticalRatioEvaluate, avgVerticalRatio, mutableStateL0, mutableStateG, mutableStateZ, false, (Function1) objRememberedValue, composer2, 12582912, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit x(RunningPosturePagerAdapter runningPosturePagerAdapter, Composer composer, int i) {
        Composer composer2;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1673258514, i, -1, "com.heytap.sports.record.details.running.RunningPosturePagerAdapter.onBindViewHolder.<anonymous> (RunningPosturePagerAdapter.kt:60)");
            }
            long j = runningPosturePagerAdapter.duration;
            RunExtra runExtra = runningPosturePagerAdapter.runExtra;
            int stanceBalanceEvaluate = runExtra != null ? runExtra.getStanceBalanceEvaluate() : 0;
            RunExtra runExtra2 = runningPosturePagerAdapter.runExtra;
            int avgBalance = runExtra2 != null ? runExtra2.getAvgBalance() : -1;
            MutableState<List<TimeStampedData>> mutableStateC0 = runningPosturePagerAdapter.chartVM.c0();
            MutableState<List<RunningPostureVideoEntity>> mutableStateZ = runningPosturePagerAdapter.recordVM.Z();
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = RunningPosturePagerAdapter$onBindViewHolder$1$1$1.INSTANCE;
                composer2 = composer;
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                composer2 = composer;
            }
            TouchdownBalancePageKt.F(j, stanceBalanceEvaluate, avgBalance, mutableStateC0, mutableStateZ, false, (Function1) objRememberedValue, composer2, 1572864, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y(RunningPosturePagerAdapter runningPosturePagerAdapter, Composer composer, int i) {
        Composer composer2;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-982379689, i, -1, "com.heytap.sports.record.details.running.RunningPosturePagerAdapter.onBindViewHolder.<anonymous> (RunningPosturePagerAdapter.kt:73)");
            }
            long j = runningPosturePagerAdapter.duration;
            RunExtra runExtra = runningPosturePagerAdapter.runExtra;
            int avgStance = runExtra != null ? runExtra.getAvgStance() : -1;
            RunExtra runExtra2 = runningPosturePagerAdapter.runExtra;
            int stanceTimeEvaluate = runExtra2 != null ? runExtra2.getStanceTimeEvaluate() : 0;
            MutableState<List<HealthCandleEntry>> mutableStateD0 = runningPosturePagerAdapter.chartVM.d0();
            MutableState<Float> mutableStateG = runningPosturePagerAdapter.chartVM.G();
            MutableState<List<RunningPostureVideoEntity>> mutableStateZ = runningPosturePagerAdapter.recordVM.Z();
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = RunningPosturePagerAdapter$onBindViewHolder$2$1$1.INSTANCE;
                composer2 = composer;
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                composer2 = composer;
            }
            TouchdownTimePageKt.A(j, avgStance, stanceTimeEvaluate, mutableStateD0, mutableStateG, mutableStateZ, false, (Function1) objRememberedValue, composer2, 12582912, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit z(RunningPosturePagerAdapter runningPosturePagerAdapter, Composer composer, int i) {
        Composer composer2;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1375378634, i, -1, "com.heytap.sports.record.details.running.RunningPosturePagerAdapter.onBindViewHolder.<anonymous> (RunningPosturePagerAdapter.kt:87)");
            }
            long j = runningPosturePagerAdapter.duration;
            RunExtra runExtra = runningPosturePagerAdapter.runExtra;
            int verticalEvaluate = runExtra != null ? runExtra.getVerticalEvaluate() : 0;
            RunExtra runExtra2 = runningPosturePagerAdapter.runExtra;
            int avgVertical = runExtra2 != null ? runExtra2.getAvgVertical() : 0;
            MutableState<List<HealthCandleEntry>> mutableStateK0 = runningPosturePagerAdapter.chartVM.k0();
            MutableState<Float> mutableStateG = runningPosturePagerAdapter.chartVM.G();
            MutableState<List<RunningPostureVideoEntity>> mutableStateZ = runningPosturePagerAdapter.recordVM.Z();
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = RunningPosturePagerAdapter$onBindViewHolder$3$1$1.INSTANCE;
                composer2 = composer;
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                composer2 = composer;
            }
            VerticalAmplitudePageKt.A(j, verticalEvaluate, avgVertical, mutableStateK0, mutableStateG, mutableStateZ, false, (Function1) objRememberedValue, composer2, 12582912, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        composeView.setForceDarkAllowed(false);
        return new ViewHolder(composeView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.pageIndexList.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ComposeView view = holder.getView();
        view.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        int i = this.pageIndexList[position];
        if (i == PAGER.TOUCHDOWN_BALANCE.getIndex()) {
            view.setContent(ComposableLambdaKt.composableLambdaInstance(-1673258514, true, new Function2() { // from class: com.oplus.aiunit.vision.bdh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunningPosturePagerAdapter.x(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
            return;
        }
        if (i == PAGER.TOUCHDOWN_TIME.getIndex()) {
            view.setContent(ComposableLambdaKt.composableLambdaInstance(-982379689, true, new Function2() { // from class: com.oplus.aiunit.vision.cdh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunningPosturePagerAdapter.y(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        } else if (i == PAGER.VERTICAL_AMPLITUDE.getIndex()) {
            view.setContent(ComposableLambdaKt.composableLambdaInstance(-1375378634, true, new Function2() { // from class: com.oplus.aiunit.vision.ddh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunningPosturePagerAdapter.z(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        } else if (i == PAGER.VERTICAL_STRIDE_RATIO.getIndex()) {
            view.setContent(ComposableLambdaKt.composableLambdaInstance(-1768377579, true, new Function2() { // from class: com.oplus.aiunit.vision.edh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RunningPosturePagerAdapter.A(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }
}
