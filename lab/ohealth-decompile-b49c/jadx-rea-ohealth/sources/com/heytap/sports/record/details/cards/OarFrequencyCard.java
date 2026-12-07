package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.core.widget.charts.HealthLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.adapter.ChartUiKey;
import com.heytap.sports.record.details.cards.OarFrequencyCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\f*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u000f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/heytap/sports/record/details/cards/OarFrequencyCard;", "Lcom/heytap/sports/record/details/cards/e0;", "<init>", "()V", "", "value", "U", "(F)F", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/sports/record/details/adapter/ChartUiKey;", "q", "()Ljava/util/List;", "Landroidx/compose/ui/platform/ComposeView;", "z", "(Landroidx/compose/ui/platform/ComposeView;)V", "N", "(Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/databaseengine/model/RunExtra;", "t", "Lcom/heytap/databaseengine/model/RunExtra;", "runExtra", "", "u", "J", "duration", "Landroidx/compose/runtime/MutableState;", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "v", "Landroidx/compose/runtime/MutableState;", "chartList", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOarFrequencyCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OarFrequencyCard.kt\ncom/heytap/sports/record/details/cards/OarFrequencyCard\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,121:1\n1225#2,6:122\n1225#2,6:129\n1225#2,6:135\n1225#2,6:141\n77#3:128\n*S KotlinDebug\n*F\n+ 1 OarFrequencyCard.kt\ncom/heytap/sports/record/details/cards/OarFrequencyCard\n*L\n60#1:122,6\n87#1:129,6\n90#1:135,6\n91#1:141,6\n79#1:128\n*E\n"})
/* loaded from: classes7.dex */
public final class OarFrequencyCard extends e0 {
    public static final int x = 8;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public RunExtra runExtra = new RunExtra(0, 0, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0, 0, null, 0, 0, 0, 0, 0, 0, null, null, null, null, 0, 0, 0.0f, 0, 0, 0, 0, null, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, null, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, 8388607, null);

    /* renamed from: u, reason: from kotlin metadata */
    public long duration = 120000;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final MutableState<List<TimeStampedData>> chartList = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);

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

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0114  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit O(final OarFrequencyCard oarFrequencyCard, int i, long j, List list, ColumnScope LayoutCardRoot, Composer composer, int i2) {
        Function2 function2;
        boolean zChangedInstance;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(LayoutCardRoot, "$this$LayoutCardRoot");
        if ((i2 & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1114597498, i2, -1, "com.heytap.sports.record.details.cards.OarFrequencyCard.LayoutCard.<anonymous> (OarFrequencyCard.kt:68)");
            }
            SportCardComposeKt.h0(R$string.sports_title_paddle, null, composer, 0, 2);
            String strStringResource = StringResources_androidKt.stringResource(R$string.sports_avg_paddle, composer, 0);
            String strH = c3d.h(oarFrequencyCard.runExtra.getAvgRowingFreq());
            int i3 = R$string.sports_avg_paddle_unit;
            String strStringResource2 = StringResources_androidKt.stringResource(i3, composer, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R$string.sports_max_paddle, composer, 0);
            String strH2 = c3d.h(oarFrequencyCard.runExtra.getMaxRowingFreq());
            String strStringResource4 = StringResources_androidKt.stringResource(i3, composer, 0);
            int iM2113toArgb8_81llA = ColorKt.m2113toArgb8_81llA(ColorResources_androidKt.colorResource(R$color.sports_health_charts_pace, composer, 0));
            Drawable drawable = AppCompatResources.getDrawable((Context) composer.consume(AndroidCompositionLocals_androidKt.getLocalContext()), R$drawable.sports_health_charts_pace_fill);
            Intrinsics.checkNotNull(drawable);
            float unit = j / ((float) TimeUnit.SECOND.getUnit());
            SportChartDataUtils sportChartDataUtils = SportChartDataUtils.a;
            float fU = sportChartDataUtils.u(j) * 60.0f;
            float fI = sportChartDataUtils.i(list);
            Object objRememberedValue2 = composer.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.oplus.aiunit.vision.tad
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OarFrequencyCard.Q(((Float) obj).floatValue(), ((Float) obj2).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function2 function22 = (Function2) objRememberedValue2;
            boolean zChangedInstance2 = composer.changedInstance(oarFrequencyCard);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2) {
                function2 = function22;
            } else {
                function2 = function22;
                if (objRememberedValue3 == companion.getEmpty()) {
                }
                Function1 function1 = (Function1) objRememberedValue3;
                zChangedInstance = composer.changedInstance(oarFrequencyCard);
                objRememberedValue = composer.rememberedValue();
                if (!zChangedInstance || objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.uad
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OarFrequencyCard.P(this.i, (HealthLineChart) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                SportCardComposeKt.b0(false, strStringResource, strH, strStringResource2, strStringResource3, strH2, strStringResource4, iM2113toArgb8_81llA, drawable, false, i, unit, fU, fI, list, function2, function1, (Function1) objRememberedValue, null, null, composer, 0, 196614, 786945);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            objRememberedValue3 = new OarFrequencyCard$LayoutCard$3$2$1(oarFrequencyCard);
            composer.updateRememberedValue(objRememberedValue3);
            Function1 function12 = (Function1) objRememberedValue3;
            zChangedInstance = composer.changedInstance(oarFrequencyCard);
            objRememberedValue = composer.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.uad
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OarFrequencyCard.P(this.i, (HealthLineChart) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
                SportCardComposeKt.b0(false, strStringResource, strH, strStringResource2, strStringResource3, strH2, strStringResource4, iM2113toArgb8_81llA, drawable, false, i, unit, fU, fI, list, function2, function12, (Function1) objRememberedValue, null, null, composer, 0, 196614, 786945);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit P(OarFrequencyCard oarFrequencyCard, HealthLineChart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SportCardComposeKt.B0(it, Float.valueOf(oarFrequencyCard.runExtra.getAvgRowingFreq()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float[] Q(float f, float f2) {
        return new float[]{0.0f, ((float) (Math.ceil(f2 / 10.0d) * 10)) + 10.0f};
    }

    public static final Unit R(OarFrequencyCard oarFrequencyCard, int i, Composer composer, int i2) {
        oarFrequencyCard.N(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit S(OarFrequencyCard oarFrequencyCard, int i, Composer composer, int i2) {
        oarFrequencyCard.N(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float U(float value) {
        if (value < 0.0f) {
            return 0.0f;
        }
        if (value > 1000.0f) {
            return 1000.0f;
        }
        return value;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(OarFrequencyCard oarFrequencyCard, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(574147508, i, -1, "com.heytap.sports.record.details.cards.OarFrequencyCard.initCompose.<anonymous> (OarFrequencyCard.kt:55)");
            }
            oarFrequencyCard.N(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit W(final OarFrequencyCard oarFrequencyCard, LifecycleOwner lifecycleOwner, OneTimeSport oneTimeSport) {
        LiveData<List<TimeStampedData>> liveDataW;
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport != null ? oneTimeSport.getMetaData() : null, SportMetaData.class);
        if (sportMetaData == null) {
            f2b.g("OarFrequencyCard", "OarFrequencyCard no metaData");
            return Unit.INSTANCE;
        }
        if (sportMetaData.getTotalTime() > 0) {
            oarFrequencyCard.duration = sportMetaData.getTotalTime();
        }
        RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData.getRunExtra(), RunExtra.class);
        if (runExtra != null) {
            oarFrequencyCard.runExtra = runExtra;
        }
        SportChartDataViewModel viewModel = oarFrequencyCard.getViewModel();
        if (viewModel != null && (liveDataW = viewModel.W()) != null) {
            liveDataW.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.pad
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OarFrequencyCard.X(this.i, (List) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit X(OarFrequencyCard oarFrequencyCard, List list) {
        MutableState<List<TimeStampedData>> mutableState = oarFrequencyCard.chartList;
        Intrinsics.checkNotNull(list);
        mutableState.setValue(CollectionsKt.toMutableList((Collection) list));
        f2b.c("OarFrequencyCard", "list:" + CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.vad
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OarFrequencyCard.Y((TimeStampedData) obj);
            }
        }, 31, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence Y(TimeStampedData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTimestamp() + ":" + it.getY();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void N(@Nullable Composer composer, final int i) {
        int i2;
        final OarFrequencyCard oarFrequencyCard;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2037003763);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            oarFrequencyCard = this;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2037003763, i2, -1, "com.heytap.sports.record.details.cards.OarFrequencyCard.LayoutCard (OarFrequencyCard.kt:58)");
            }
            if (composerStartRestartGroup.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(this.chartList);
            }
            if (this.chartList.getValue().isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.qad
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OarFrequencyCard.S(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final List mutableList = CollectionsKt.toMutableList((Collection) this.chartList.getValue());
            final long timestamp = (mutableList.isEmpty() || ((TimeStampedData) CollectionsKt.last(mutableList)).getTimestamp() <= this.duration) ? this.duration : ((TimeStampedData) CollectionsKt.last(mutableList)).getTimestamp();
            final int i3 = 100;
            oarFrequencyCard = this;
            SportCardComposeKt.X(ComposableLambdaKt.rememberComposableLambda(-1114597498, true, new Function3() { // from class: com.oplus.aiunit.vision.rad
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return OarFrequencyCard.O(this.i, i3, timestamp, mutableList, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.sad
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OarFrequencyCard.R(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        SportRecordViewModel mSportRecordViewModel;
        MutableLiveData<OneTimeSport> mutableLiveDataP;
        super.k(context, cardView);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        if (lifecycleOwner == null || (mSportRecordViewModel = getMSportRecordViewModel()) == null || (mutableLiveDataP = mSportRecordViewModel.P()) == null) {
            return;
        }
        mutableLiveDataP.observe(lifecycleOwner, new b(new Function1() { // from class: com.oplus.aiunit.vision.nad
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OarFrequencyCard.W(this.i, lifecycleOwner, (OneTimeSport) obj);
            }
        }));
    }

    @Override // com.heytap.sports.record.details.cards.e0
    @NotNull
    public List<ChartUiKey> q() {
        return CollectionsKt.listOf(ChartUiKey.DILUTION_ROWINGFREQ);
    }

    @Override // com.heytap.sports.record.details.cards.e0
    public void z(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<this>");
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(574147508, true, new Function2() { // from class: com.oplus.aiunit.vision.oad
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return OarFrequencyCard.V(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
