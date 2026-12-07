package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.ibh;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, d2 = {"Lcom/heytap/sports/record/details/cards/d;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "", "sportStartTime", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "<init>", "(Lcom/heytap/databaseengine/model/SportMetaData;JLandroidx/lifecycle/LifecycleOwner;)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "t", "Lcom/heytap/databaseengine/model/SportMetaData;", "getMetaData", "()Lcom/heytap/databaseengine/model/SportMetaData;", "u", "J", "v", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "w", "thisTimePace", "Landroidx/compose/runtime/MutableState;", "", "x", "Landroidx/compose/runtime/MutableState;", "bestPace", "y", "thisMonthPace", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAvgPaceComp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvgPaceComp.kt\ncom/heytap/sports/record/details/cards/AvgPaceComp\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,41:1\n1225#2,6:42\n1225#2,6:48\n*S KotlinDebug\n*F\n+ 1 AvgPaceComp.kt\ncom/heytap/sports/record/details/cards/AvgPaceComp\n*L\n37#1:42,6\n38#1:48,6\n*E\n"})
/* loaded from: classes7.dex */
public final class d extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final SportMetaData metaData;

    /* renamed from: u, reason: from kotlin metadata */
    public final long sportStartTime;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner lifecycleOwner;

    /* renamed from: w, reason: from kotlin metadata */
    public final long thisTimePace;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> bestPace;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Long> thisMonthPace;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public d(@NotNull SportMetaData metaData, long j, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.metaData = metaData;
        this.sportStartTime = j;
        this.lifecycleOwner = lifecycleOwner;
        this.thisTimePace = metaData.getAvgPace();
        this.bestPace = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.thisMonthPace = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0L, null, 2, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit H(d dVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-501064722, i, -1, "com.heytap.sports.record.details.cards.AvgPaceComp.initCompose.<anonymous> (AvgPaceComp.kt:36)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composer.updateRememberedValue(dVar.bestPace);
            }
            if (composer.rememberedValue() == companion.getEmpty()) {
                composer.updateRememberedValue(dVar.thisMonthPace);
            }
            ibh.g(dVar.thisTimePace, dVar.thisMonthPace.getValue().longValue(), dVar.bestPace.getValue().intValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit I(d dVar, TrackMetadataStat trackMetadataStat) {
        dVar.bestPace.setValue(Integer.valueOf(trackMetadataStat.getAvgPace()));
        return Unit.INSTANCE;
    }

    public static final Unit J(d dVar, Long l) {
        MutableState<Long> mutableState = dVar.thisMonthPace;
        Intrinsics.checkNotNull(l);
        mutableState.setValue(l);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        SportChartDataViewModel viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.I().observe(this.lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.ay0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.d.I(this.i, (TrackMetadataStat) obj);
                }
            }));
            viewModel.K().observe(this.lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.by0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return com.heytap.sports.record.details.cards.d.J(this.i, (Long) obj);
                }
            }));
            viewModel.H();
            viewModel.L(this.sportStartTime);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-501064722, true, new Function2() { // from class: com.oplus.aiunit.vision.zx0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return com.heytap.sports.record.details.cards.d.H(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
